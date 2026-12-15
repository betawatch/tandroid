// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v95 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ x95 a;

    public v95(x95 x95Var) {
        this.a = x95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        x95 x95Var = this.a;
        if (!x95Var.f() || x95Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            x95Var.c("AUTH_CANCELED");
        } else {
            x95Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
