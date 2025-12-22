package com.nfcpulseras.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0015H\u0014J\b\u0010\u001f\u001a\u00020\u0015H\u0014J\b\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\u0015H\u0002J\b\u0010\'\u001a\u00020\u0015H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\u0018\u0010/\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u00100\u001a\u00020$H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012\u00a8\u00061"}, d2 = {"Lcom/nfcpulseras/app/ui/CamareroActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/nfcpulseras/app/databinding/ActivityCamareroBinding;", "currentBracelet", "Lcom/nfcpulseras/app/data/database/entities/BraceletEntity;", "nfcHelper", "Lcom/nfcpulseras/app/utils/NFCHelper;", "prefsManager", "Lcom/nfcpulseras/app/data/PreferencesManager;", "getPrefsManager", "()Lcom/nfcpulseras/app/data/PreferencesManager;", "prefsManager$delegate", "Lkotlin/Lazy;", "repository", "Lcom/nfcpulseras/app/data/repository/NfcRepository;", "getRepository", "()Lcom/nfcpulseras/app/data/repository/NfcRepository;", "repository$delegate", "clearBraceletInfo", "", "displayBraceletInfo", "bracelet", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onResume", "performCharge", "searchBracelet", "setQuickAmount", "amount", "", "setupListeners", "setupNFC", "setupUI", "showError", "message", "", "showLoading", "show", "", "showLogoutDialog", "showSuccessDialog", "newBalance", "app_debug"})
public final class CamareroActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.nfcpulseras.app.databinding.ActivityCamareroBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy prefsManager$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy repository$delegate = null;
    private com.nfcpulseras.app.utils.NFCHelper nfcHelper;
    @org.jetbrains.annotations.Nullable()
    private com.nfcpulseras.app.data.database.entities.BraceletEntity currentBracelet;
    
    public CamareroActivity() {
        super();
    }
    
    private final com.nfcpulseras.app.data.PreferencesManager getPrefsManager() {
        return null;
    }
    
    private final com.nfcpulseras.app.data.repository.NfcRepository getRepository() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupNFC() {
    }
    
    private final void setupUI() {
    }
    
    private final void setupListeners() {
    }
    
    private final void setQuickAmount(double amount) {
    }
    
    private final void searchBracelet() {
    }
    
    private final void displayBraceletInfo(com.nfcpulseras.app.data.database.entities.BraceletEntity bracelet) {
    }
    
    private final void clearBraceletInfo() {
    }
    
    private final void performCharge() {
    }
    
    private final void showSuccessDialog(double amount, double newBalance) {
    }
    
    private final void showLogoutDialog() {
    }
    
    private final void showLoading(boolean show) {
    }
    
    private final void showError(java.lang.String message) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    @java.lang.Override()
    protected void onNewIntent(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
    }
}