package com.nfcpulseras.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J4\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0011H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001bJ \u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010&J4\u0010\'\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b(\u0010\u0015J<\u0010)\u001a\b\u0012\u0004\u0012\u00020#0\f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b,\u0010-R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006."}, d2 = {"Lcom/nfcpulseras/app/data/repository/NfcRepository;", "", "database", "Lcom/nfcpulseras/app/data/database/AppDatabase;", "(Lcom/nfcpulseras/app/data/database/AppDatabase;)V", "braceletDao", "Lcom/nfcpulseras/app/data/database/dao/BraceletDao;", "transactionDao", "Lcom/nfcpulseras/app/data/database/dao/TransactionDao;", "userDao", "Lcom/nfcpulseras/app/data/database/dao/UserDao;", "chargeBracelet", "Lkotlin/Result;", "Lcom/nfcpulseras/app/data/database/entities/BraceletEntity;", "nfcId", "", "amount", "", "userId", "", "chargeBracelet-BWLJW6A", "(Ljava/lang/String;DJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBracelet", "initialBalance", "createBracelet-0E7RQCE", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBracelet", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStatistics", "Lcom/nfcpulseras/app/data/repository/Statistics;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionsByBracelet", "", "Lcom/nfcpulseras/app/data/database/entities/TransactionEntity;", "login", "Lcom/nfcpulseras/app/data/database/entities/UserEntity;", "email", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rechargeBracelet", "rechargeBracelet-BWLJW6A", "register", "name", "role", "register-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class NfcRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nfcpulseras.app.data.database.AppDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nfcpulseras.app.data.database.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nfcpulseras.app.data.database.dao.BraceletDao braceletDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nfcpulseras.app.data.database.dao.TransactionDao transactionDao = null;
    
    public NfcRepository(@org.jetbrains.annotations.NotNull()
    com.nfcpulseras.app.data.database.AppDatabase database) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nfcpulseras.app.data.database.entities.UserEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBracelet(@org.jetbrains.annotations.NotNull()
    java.lang.String nfcId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nfcpulseras.app.data.database.entities.BraceletEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getStatistics(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nfcpulseras.app.data.repository.Statistics> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTransactionsByBracelet(@org.jetbrains.annotations.NotNull()
    java.lang.String nfcId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nfcpulseras.app.data.database.entities.TransactionEntity>> $completion) {
        return null;
    }
}