// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z85 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ b95 a;

    public z85(b95 b95Var) {
        this.a = b95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        b95 b95Var = this.a;
        if (!b95Var.f() || b95Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            b95Var.c("AUTH_CANCELED");
        } else {
            b95Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
