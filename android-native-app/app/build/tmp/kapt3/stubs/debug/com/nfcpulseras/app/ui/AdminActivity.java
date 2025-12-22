package com.nfcpulseras.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e\u00a8\u0006!"}, d2 = {"Lcom/nfcpulseras/app/ui/AdminActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/nfcpulseras/app/databinding/ActivityAdminBinding;", "prefsManager", "Lcom/nfcpulseras/app/data/PreferencesManager;", "getPrefsManager", "()Lcom/nfcpulseras/app/data/PreferencesManager;", "prefsManager$delegate", "Lkotlin/Lazy;", "repository", "Lcom/nfcpulseras/app/data/repository/NfcRepository;", "getRepository", "()Lcom/nfcpulseras/app/data/repository/NfcRepository;", "repository$delegate", "displayStats", "", "stats", "Lcom/nfcpulseras/app/data/repository/Statistics;", "loadStats", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupListeners", "setupUI", "showError", "message", "", "showLoading", "show", "", "showLogoutDialog", "app_debug"})
public final class AdminActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.nfcpulseras.app.databinding.ActivityAdminBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy prefsManager$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy repository$delegate = null;
    
    public AdminActivity() {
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
    
    private final void setupUI() {
    }
    
    private final void setupListeners() {
    }
    
    private final void loadStats() {
    }
    
    private final void displayStats(com.nfcpulseras.app.data.repository.Statistics stats) {
    }
    
    private final void showLogoutDialog() {
    }
    
    private final void showLoading(boolean show) {
    }
    
    private final void showError(java.lang.String message) {
    }
}