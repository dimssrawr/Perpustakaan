package com.smartlibrary.data.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\'J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\tH\'J\u0018\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b0\t2\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\'J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0017"}, d2 = {"Lcom/smartlibrary/data/database/LoanDao;", "", "getActiveLoan", "Lcom/smartlibrary/data/model/Loan;", "userId", "", "bookId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveLoanCountFlow", "Lkotlinx/coroutines/flow/Flow;", "getAllLoansFlow", "", "getLoanById", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLoansByUserIdFlow", "getTotalLoanCountFlow", "insertLoan", "", "loan", "(Lcom/smartlibrary/data/model/Loan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLoan", "", "app_debug"})
@androidx.room.Dao()
public abstract interface LoanDao {
    
    @androidx.room.Query(value = "SELECT * FROM loans WHERE userId = :userId ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Loan>> getLoansByUserIdFlow(int userId);
    
    @androidx.room.Query(value = "SELECT * FROM loans ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.smartlibrary.data.model.Loan>> getAllLoansFlow();
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM loans WHERE status = \'BORROWED\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Integer> getActiveLoanCountFlow();
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM loans")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Integer> getTotalLoanCountFlow();
    
    @androidx.room.Query(value = "SELECT * FROM loans WHERE id = :id LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLoanById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.Loan> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM loans WHERE userId = :userId AND bookId = :bookId AND status = \'BORROWED\' LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getActiveLoan(int userId, int bookId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smartlibrary.data.model.Loan> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertLoan(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Loan loan, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateLoan(@org.jetbrains.annotations.NotNull()
    com.smartlibrary.data.model.Loan loan, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}