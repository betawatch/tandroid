// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class z33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w43 b;

    public /* synthetic */ z33(w43 w43Var, byte b) {
        this.a = b;
        this.b = w43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w43 w43Var = this.b;
        switch (b) {
            case 0:
                w43Var.b(new k33((CharSequence) null, (byte) 2));
                break;
            case 1:
                w43Var.b(new k33((CharSequence) null, (byte) 2));
                break;
            case 2:
                w43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(w43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(w43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(w43Var);
                break;
            case 6:
                w43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(w43Var);
                break;
            case 8:
                w43Var.onResult(null);
                break;
            case 9:
                w43Var.b(new uz4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                w43Var.b(new uz4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
