package com.nfcpulseras.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\tH\u0002J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0016H\u0016J\u001a\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0002J\b\u0010&\u001a\u00020\u0016H\u0002J\u0010\u0010\'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020/H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013\u00a8\u00060"}, d2 = {"Lcom/nfcpulseras/app/ui/RechargeFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/nfcpulseras/app/databinding/FragmentRechargeBinding;", "binding", "getBinding", "()Lcom/nfcpulseras/app/databinding/FragmentRechargeBinding;", "currentBracelet", "Lcom/nfcpulseras/app/data/database/entities/BraceletEntity;", "prefsManager", "Lcom/nfcpulseras/app/data/PreferencesManager;", "getPrefsManager", "()Lcom/nfcpulseras/app/data/PreferencesManager;", "prefsManager$delegate", "Lkotlin/Lazy;", "repository", "Lcom/nfcpulseras/app/data/repository/NfcRepository;", "getRepository", "()Lcom/nfcpulseras/app/data/repository/NfcRepository;", "repository$delegate", "clearBraceletInfo", "", "displayBraceletInfo", "bracelet", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "performRecharge", "searchBracelet", "setupListeners", "showError", "message", "", "showLoading", "show", "", "showSuccessDialog", "newBalance", "", "app_debug"})
public final class RechargeFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.nfcpulseras.app.databinding.FragmentRechargeBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy repository$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy prefsManager$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private com.nfcpulseras.app.data.database.entities.BraceletEntity currentBracelet;
    
    public RechargeFragment() {
        super();
    }
    
    private final com.nfcpulseras.app.databinding.FragmentRechargeBinding getBinding() {
        return null;
    }
    
    private final com.nfcpulseras.app.data.repository.NfcRepository getRepository() {
        return null;
    }
    
    private final com.nfcpulseras.app.data.PreferencesManager getPrefsManager() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupListeners() {
    }
    
    private final void searchBracelet() {
    }
    
    private final void displayBraceletInfo(com.nfcpulseras.app.data.database.entities.BraceletEntity bracelet) {
    }
    
    private final void clearBraceletInfo() {
    }
    
    private final void performRecharge() {
    }
    
    private final void showSuccessDialog(double newBalance) {
    }
    
    private final void showLoading(boolean show) {
    }
    
    private final void showError(java.lang.String message) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}