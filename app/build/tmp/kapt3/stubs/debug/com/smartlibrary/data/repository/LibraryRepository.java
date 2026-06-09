package com.smartlibrary.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ.\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010$J \u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010&J\u0018\u0010\'\u001a\u0004\u0018\u00010\u00102\u0006\u0010(\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010+J\u0018\u0010,\u001a\u0004\u0018\u00010\u00132\u0006\u0010(\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010)J\u001a\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\n2\u0006\u0010\u001b\u001a\u00020\u000bJ\u0018\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010(\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010)J\u0018\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u00101J\u0016\u00102\u001a\u0002032\u0006\u0010#\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010$J\u0016\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u00106J\u0016\u00107\u001a\u0002032\u0006\u00108\u001a\u00020/H\u0086@\u00a2\u0006\u0002\u00109J\u001e\u0010:\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010=J\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010?\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u00101J\u0016\u0010@\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010$J\u0016\u0010A\u001a\u00020\"2\u0006\u00105\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u00106R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006B"}, d2 = {"Lcom/smartlibrary/data/repository/LibraryRepository;", "", "userDao", "Lcom/smartlibrary/data/database/UserDao;", "bookDao", "Lcom/smartlibrary/data/database/BookDao;", "loanDao", "Lcom/smartlibrary/data/database/LoanDao;", "(Lcom/smartlibrary/data/database/UserDao;Lcom/smartlibrary/data/database/BookDao;Lcom/smartlibrary/data/database/LoanDao;)V", "activeLoanCountFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getActiveLoanCountFlow", "()Lkotlinx/coroutines/flow/Flow;", "allBooksFlow", "", "Lcom/smartlibrary/data/model/Book;", "getAllBooksFlow", "allLoansFlow", "Lcom/smartlibrary/data/model/Loan;", "getAllLoansFlow", "featuredBooksFlow", "getFeaturedBooksFlow", "totalLoanCountFlow", "getTotalLoanCountFlow", "borrowBook", "", "userId", "username", "", "bookId", "loanDate", "(ILjava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBook", "", "book", "(Lcom/smartlibrary/data/model/Book;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveLoan", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookById", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookCount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLoanById", "getLoansByUserIdFlow", "getUserById", "Lcom/smartlibrary/data/model/User;", "getUserByUsername", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBook", "", "insertLoan", "loan", "(Lcom/smartlibrary/data/model/Loan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerUser", "user", "(Lcom/smartlibrary/data/model/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "returnBook", "loanId", "returnDate", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchBooks", "query", "updateBook", "updateLoan", "app_debug"})
public final class LibraryRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.smartlibrary.data.database.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smartlibrary.data.database.BookDao bookDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smartlibrary.data.database.LoanDao loanDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Book>> allBooksFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Book>> featuredBooksFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Loan>> allLoansFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Integer> activeLoanCountFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Integer> totalLoanCountFlow = null;
    
    public LibraryRepository(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.database.UserDao userDao, @org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.database.BookDao bookDao, @org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.database.LoanDao loanDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUserByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUserById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object registerUser(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.User user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Book>> getAllBooksFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Book>> getFeaturedBooksFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchBooks(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.smartlibrary.data.model.Book>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBookById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.Book> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertBook(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Book book, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateBook(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Book book, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteBook(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Book book, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBookCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Loan>> getLoansByUserIdFlow(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Loan>> getAllLoansFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getActiveLoanCountFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getTotalLoanCountFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLoanById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.Loan> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getActiveLoan(int userId, int bookId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.Loan> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertLoan(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Loan loan, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateLoan(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Loan loan, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object borrowBook(int userId, @org.jetbrains.annotations.NotNull()
    java.lang.String username, int bookId, @org.jetbrains.annotations.NotNull()
    java.lang.String loanDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object returnBook(int loanId, @org.jetbrains.annotations.NotNull()
    java.lang.String returnDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
}