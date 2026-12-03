// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vk4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ sfd a;

    public vk4(sfd sfdVar) {
        this.a = sfdVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((s50) this.a.a).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((s50) this.a.a).c.a;
        if (weakReference.get() == null || !((kk0) weakReference.get()).l) {
            return;
        }
        kk0 kk0Var = (kk0) weakReference.get();
        sn7 sn7Var = kk0Var.s;
        if (sn7Var == null) {
            sn7Var = new sn7();
            kk0Var.s = sn7Var;
        }
        kk0.f(sn7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((s50) this.a.a).c.a;
        if (weakReference.get() != null) {
            kk0 kk0Var = (kk0) weakReference.get();
            sn7 sn7Var = kk0Var.r;
            if (sn7Var == null) {
                sn7Var = new sn7();
                kk0Var.r = sn7Var;
            }
            kk0.f(sn7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        sfd sfdVar = this.a;
        no3 f = wk4.f(wk4.b(authenticationResult));
        sfdVar.getClass();
        fk0 fk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                fk0Var = new fk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    fk0Var = new fk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        fk0Var = new fk0(mac);
                    }
                }
            }
        }
        ((s50) sfdVar.a).c.b(new ek0(fk0Var, 2));
    }
}
