// default package

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class v75 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ x75 a;

    public v75(x75 x75Var) {
        this.a = x75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        x75 x75Var = this.a;
        if (!x75Var.f() || x75Var.f) {
            return;
        }
        if (i == 10 || i == 5) {
            x75Var.c("AUTH_CANCELED");
        } else {
            x75Var.a();
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
