package com.smartlibrary.ui.user;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/smartlibrary/ui/user/BookDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "activeLoan", "Lcom/smartlibrary/data/model/Loan;", "binding", "Lcom/smartlibrary/databinding/ActivityBookDetailBinding;", "bookId", "", "currentBook", "Lcom/smartlibrary/data/model/Book;", "repository", "Lcom/smartlibrary/data/repository/LibraryRepository;", "userId", "username", "", "loadBookDetails", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "processBorrow", "processReturn", "setupActionButton", "book", "app_debug"})
public final class BookDetailActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.smartlibrary.databinding.ActivityBookDetailBinding binding;
    private com.smartlibrary.data.repository.LibraryRepository repository;
    private int bookId = -1;
    private int userId = -1;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String username = "";
    @org.jetbrains.annotations.Nullable()
    private com.smartlibrary.data.model.Book currentBook;
    @org.jetbrains.annotations.Nullable()
    private com.smartlibrary.data.model.Loan activeLoan;
    
    public BookDetailActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadBookDetails() {
    }
    
    private final void setupActionButton(com.smartlibrary.data.model.Book book) {
    }
    
    private final void processBorrow() {
    }
    
    private final void processReturn() {
    }
}