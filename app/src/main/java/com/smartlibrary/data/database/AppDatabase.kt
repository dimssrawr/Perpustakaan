package com.smartlibrary.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.smartlibrary.data.model.Book
import com.smartlibrary.data.model.Loan
import com.smartlibrary.data.model.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [User::class, Book::class, Loan::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun bookDao(): BookDao
    abstract fun loanDao(): LoanDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "smart_library_database"
                )
                    .addCallback(AppDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.userDao(), database.bookDao())
                }
            }
        }

        suspend fun populateDatabase(userDao: UserDao, bookDao: BookDao) {
            // Add default admin
            userDao.registerUser(
                User(
                    username = "admin",
                    password = "admin123",
                    email = "admin@smartlibrary.com",
                    fullName = "Administrator Utama",
                    role = "ADMIN"
                )
            )
            // Add default user
            userDao.registerUser(
                User(
                    username = "user",
                    password = "user123",
                    email = "dimas@smartlibrary.com",
                    fullName = "Dimas Prabowo",
                    role = "USER"
                )
            )

            // Add default books
            val books = listOf(
                Book(
                    title = "Laskar Pelangi",
                    author = "Andrea Hirata",
                    publisher = "Bentang Pustaka",
                    description = "Laskar Pelangi menceritakan tentang kehidupan 10 anak dari keluarga miskin di Pulau Belitung yang berjuang menempuh pendidikan di sekolah Muhammadiyah yang serba kekurangan namun penuh dengan mimpi.",
                    category = "Fiksi",
                    stock = 5
                ),
                Book(
                    title = "Bumi",
                    author = "Tere Liye",
                    publisher = "Gramedia Pustaka Utama",
                    description = "Bumi adalah buku pertama dari serial petualangan dunia paralel. Mengisahkan tentang Raib, gadis berumur 15 tahun yang bisa menghilang, dan petualangan menakjubkannya bersama teman-temannya.",
                    category = "Petualangan",
                    stock = 3
                ),
                Book(
                    title = "Filosofi Teras",
                    author = "Henry Manampiring",
                    publisher = "Kompas Penerbit Buku",
                    description = "Filosofi Teras adalah sebuah buku pengantar filsafat Stoisisme yang ditulis khusus dengan bahasa yang santai dan dekat dengan kehidupan milenial dan gen Z untuk melatih ketangguhan mental.",
                    category = "Self Development",
                    stock = 4
                ),
                Book(
                    title = "Dilan: Dia adalah Dilanku Tahun 1990",
                    author = "Pidi Baiq",
                    publisher = "Pastel Books",
                    description = "Mengisahkan tentang Milea yang bertemu dengan Dilan, seorang panglima tempur geng motor di Bandung pada tahun 1990. Kisah cinta remaja yang unik, puitis, dan penuh kenangan.",
                    category = "Romantis",
                    stock = 6
                ),
                Book(
                    title = "Atomic Habits",
                    author = "James Clear",
                    publisher = "Gramedia Pustaka Utama",
                    description = "Atomic Habits menyajikan sistem praktis untuk membentuk kebiasaan baik dan menghilangkan kebiasaan buruk. Pelajari bagaimana perubahan kecil 1% setiap hari bisa menghasilkan dampak luar biasa.",
                    category = "Self Development",
                    stock = 2
                )
            )

            for (book in books) {
                bookDao.insertBook(book)
            }
        }
    }
}
