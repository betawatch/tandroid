// default package

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yi4 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ wbd a;

    public yi4(wbd wbdVar) {
        this.a = wbdVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((v40) this.a.b).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((v40) this.a.b).c.a;
        if (weakReference.get() == null || !((mj0) weakReference.get()).l) {
            return;
        }
        mj0 mj0Var = (mj0) weakReference.get();
        al7 al7Var = mj0Var.s;
        if (al7Var == null) {
            al7Var = new al7();
            mj0Var.s = al7Var;
        }
        mj0.f(al7Var, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((v40) this.a.b).c.a;
        if (weakReference.get() != null) {
            mj0 mj0Var = (mj0) weakReference.get();
            al7 al7Var = mj0Var.r;
            if (al7Var == null) {
                al7Var = new al7();
                mj0Var.r = al7Var;
            }
            mj0.f(al7Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        wbd wbdVar = this.a;
        zm3 f = zi4.f(zi4.b(authenticationResult));
        wbdVar.getClass();
        hj0 hj0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                hj0Var = new hj0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    hj0Var = new hj0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        hj0Var = new hj0(mac);
                    }
                }
            }
        }
        ((v40) wbdVar.b).c.b(new gj0(hj0Var, 2));
    }
}
