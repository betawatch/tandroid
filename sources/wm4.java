// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wm4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ yu9 a;

    public wm4(yu9 yu9Var) {
        this.a = yu9Var;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((x60) this.a.b).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((x60) this.a.b).c.a;
        if (weakReference.get() == null || !((kl0) weakReference.get()).l) {
            return;
        }
        kl0 kl0Var = (kl0) weakReference.get();
        hq7 hq7Var = kl0Var.s;
        if (hq7Var == null) {
            hq7Var = new hq7();
            kl0Var.s = hq7Var;
        }
        kl0.f(hq7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((x60) this.a.b).c.a;
        if (weakReference.get() != null) {
            kl0 kl0Var = (kl0) weakReference.get();
            hq7 hq7Var = kl0Var.r;
            if (hq7Var == null) {
                hq7Var = new hq7();
                kl0Var.r = hq7Var;
            }
            kl0.f(hq7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        yu9 yu9Var = this.a;
        bl2 f = xm4.f(xm4.b(authenticationResult));
        yu9Var.getClass();
        fl0 fl0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                fl0Var = new fl0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    fl0Var = new fl0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        fl0Var = new fl0(mac);
                    }
                }
            }
        }
        ((x60) yu9Var.b).c.b(new el0(fl0Var, 2));
    }
}
