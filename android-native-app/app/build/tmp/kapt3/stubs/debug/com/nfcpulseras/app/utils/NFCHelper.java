package com.nfcpulseras.app.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\nJ\u0010\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001a\u0010\u001a\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/nfcpulseras/app/utils/NFCHelper;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "onTagDetectedListener", "Lkotlin/Function1;", "", "", "bytesToHex", "bytes", "", "disableForegroundDispatch", "enableForegroundDispatch", "handleIntent", "intent", "Landroid/content/Intent;", "isNFCAvailable", "", "isNFCEnabled", "readNdefMessage", "tag", "Landroid/nfc/Tag;", "readTagId", "setOnTagDetectedListener", "listener", "Companion", "app_debug"})
public final class NFCHelper {
    @org.jetbrains.annotations.NotNull()
    private final android.app.Activity activity = null;
    @org.jetbrains.annotations.Nullable()
    private android.nfc.NfcAdapter nfcAdapter;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onTagDetectedListener;
    @org.jetbrains.annotations.NotNull()
    public static final com.nfcpulseras.app.utils.NFCHelper.Companion Companion = null;
    
    public NFCHelper(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity) {
        super();
    }
    
    public final boolean isNFCAvailable() {
        return false;
    }
    
    public final boolean isNFCEnabled() {
        return false;
    }
    
    public final void setOnTagDetectedListener(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> listener) {
    }
    
    public final void enableForegroundDispatch() {
    }
    
    public final void disableForegroundDispatch() {
    }
    
    public final void handleIntent(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
    }
    
    private final java.lang.String readTagId(android.nfc.Tag tag) {
        return null;
    }
    
    private final java.lang.String bytesToHex(byte[] bytes) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String readNdefMessage(@org.jetbrains.annotations.NotNull()
    android.nfc.Tag tag) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/nfcpulseras/app/utils/NFCHelper$Companion;", "", "()V", "showNFCSettings", "", "activity", "Landroid/app/Activity;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final void showNFCSettings(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity) {
        }
    }
}