package com.nfcpulseras.app.data.database.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\rH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0014"}, d2 = {"Lcom/nfcpulseras/app/data/database/dao/BraceletDao;", "", "getActiveBracelets", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllActiveBracelets", "", "Lcom/nfcpulseras/app/data/database/entities/BraceletEntity;", "getBraceletByNfcId", "nfcId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalBalance", "", "getTotalBracelets", "insertBracelet", "", "bracelet", "(Lcom/nfcpulseras/app/data/database/entities/BraceletEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBracelet", "app_debug"})
@androidx.room.Dao()
public abstract interface BraceletDao {
    
    @androidx.room.Query(value = "SELECT * FROM bracelets WHERE nfcId = :nfcId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getBraceletByNfcId(@org.jetbrains.annotations.NotNull()
    java.lang.String nfcId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nfcpulseras.app.data.database.entities.BraceletEntity> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBracelet(@org.jetbrains.annotations.NotNull()
    com.nfcpulseras.app.data.database.entities.BraceletEntity bracelet, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateBracelet(@org.jetbrains.annotations.NotNull()
    com.nfcpulseras.app.data.database.entities.BraceletEntity bracelet, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM bracelets WHERE isActive = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllActiveBracelets(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nfcpulseras.app.data.database.entities.BraceletEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM bracelets")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalBracelets(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM bracelets WHERE isActive = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getActiveBracelets(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(balance) FROM bracelets")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalBalance(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
}