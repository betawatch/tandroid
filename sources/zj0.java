// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class zj0 extends zr4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public kk0 m0;

    @Override // zr4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && ezd.b(this.m0.c())) {
            kk0 kk0Var = this.m0;
            kk0Var.o = true;
            this.l0.postDelayed(new yj0(kk0Var, (byte) 2), 250L);
        }
    }

    @Override // zr4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        cs4 k = k();
        if (k == null || !k.isChangingConfigurations()) {
            O(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        if (i == 3 || !this.m0.o) {
            if (S()) {
                this.m0.j = i;
                if (i == 1) {
                    V(10, gre.a(n(), 10));
                }
            }
            kk0 kk0Var = this.m0;
            aj2 aj2Var = kk0Var.g;
            if (aj2Var == null) {
                aj2Var = new aj2((byte) 14, false);
                kk0Var.g = aj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) aj2Var.b;
            if (cancellationSignal != null) {
                try {
                    wb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                aj2Var.b = null;
            }
            l41 l41Var = (l41) aj2Var.c;
            if (l41Var != null) {
                try {
                    l41Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                aj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            he0 he0Var = new he0(p());
            he0Var.h(this);
            he0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    kk0 kk0Var = this.m0;
                    kk0Var.n = true;
                    this.l0.postDelayed(new yj0(kk0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            ct4 p = p();
            uk4 uk4Var = (uk4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (uk4Var != null) {
                if (uk4Var.t()) {
                    uk4Var.O(false);
                    return;
                }
                he0 he0Var = new he0(p);
                he0Var.h(uk4Var);
                he0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && ezd.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            cs4 k = k();
            if (k != null && this.m0.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : k.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : k.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context n = n();
            return n == null || n.getPackageManager() == null || !oz7.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        cs4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = p16.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        kk0 kk0Var = this.m0;
        gk0 gk0Var = kk0Var.d;
        String str = gk0Var != null ? gk0Var.a : null;
        kk0Var.getClass();
        gk0 gk0Var2 = this.m0.d;
        Intent a2 = tj0.a(a, str, gk0Var2 != null ? gk0Var2.b : null);
        if (a2 == null) {
            U(14, q(R.string.generic_error_no_device_credential));
            return;
        }
        this.m0.m = true;
        if (S()) {
            Q();
        }
        a2.setFlags(134742016);
        startActivityForResult(a2, 1);
    }

    public final void U(int i, CharSequence charSequence) {
        V(i, charSequence);
        P();
    }

    public final void V(int i, CharSequence charSequence) {
        kk0 kk0Var = this.m0;
        if (kk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!kk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        kk0Var.l = false;
        Executor executor = kk0Var.b;
        if (executor == null) {
            executor = new xj0((byte) 1);
        }
        executor.execute(new pj0(this, i, charSequence, (byte) 0));
    }

    public final void W(ek0 ek0Var) {
        kk0 kk0Var = this.m0;
        if (kk0Var.l) {
            boolean z = false;
            kk0Var.l = false;
            Executor executor = kk0Var.b;
            if (executor == null) {
                executor = new xj0((byte) 1);
            }
            executor.execute(new pv4(this, ek0Var, z, (byte) 3));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(R.string.default_error_msg);
        }
        this.m0.d(2);
        kk0 kk0Var = this.m0;
        sn7 sn7Var = kk0Var.y;
        if (sn7Var == null) {
            sn7Var = new sn7();
            kk0Var.y = sn7Var;
        }
        kk0.f(sn7Var, charSequence);
    }

    public final void Y() {
        int i;
        CancellationSignal cancellationSignal;
        if (this.m0.k) {
            return;
        }
        if (n() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        kk0 kk0Var = this.m0;
        kk0Var.k = true;
        kk0Var.l = true;
        byte b = 14;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        no3 no3Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = uj0.d(K().getApplicationContext());
            kk0 kk0Var2 = this.m0;
            gk0 gk0Var = kk0Var2.d;
            String str2 = gk0Var != null ? gk0Var.a : null;
            kk0Var2.getClass();
            gk0 gk0Var2 = this.m0.d;
            String str3 = gk0Var2 != null ? gk0Var2.b : null;
            if (str2 != null) {
                uj0.g(d, str2);
            }
            if (str3 != null) {
                uj0.e(d, str3);
            }
            kk0 kk0Var3 = this.m0;
            String str4 = kk0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                gk0 gk0Var3 = kk0Var3.d;
                if (gk0Var3 != null && (str = gk0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new xj0((byte) 1);
                }
                kk0 kk0Var4 = this.m0;
                jk0 jk0Var = kk0Var4.h;
                if (jk0Var == null) {
                    jk0Var = new jk0(kk0Var4);
                    kk0Var4.h = jk0Var;
                }
                uj0.f(d, str, executor, jk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                gk0 gk0Var4 = this.m0.d;
                vj0.a(d, true);
            }
            int c = this.m0.c();
            if (i2 >= 30) {
                wj0.a(d, c);
            } else if (i2 >= 29) {
                vj0.b(d, ezd.b(c));
            }
            BiometricPrompt c2 = uj0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = tme.b(this.m0.e);
            kk0 kk0Var5 = this.m0;
            aj2 aj2Var = kk0Var5.g;
            if (aj2Var == null) {
                aj2Var = new aj2(b, z);
                kk0Var5.g = aj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) aj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = wb1.b();
                aj2Var.b = cancellationSignal2;
            }
            xj0 xj0Var = new xj0((byte) 0);
            kk0 kk0Var6 = this.m0;
            s50 s50Var = kk0Var6.f;
            if (s50Var == null) {
                s50Var = new s50(new ik0(kk0Var6));
                kk0Var6.f = s50Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = s50Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = p50.a(s50Var.c);
                s50Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b2 == null) {
                    uj0.b(c2, cancellationSignal2, xj0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    uj0.a(c2, b2, cancellationSignal2, xj0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = wk4.c(applicationContext);
        if (c3 == null || !wk4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = wk4.c(applicationContext);
            i = (c4 == null || !wk4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, gre.a(applicationContext, i));
            return;
        }
        if (t()) {
            this.m0.u = true;
            String str5 = Build.MODEL;
            if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                for (String str6 : applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                    if (str5.startsWith(str6)) {
                        break;
                    }
                }
            }
            this.l0.postDelayed(new qj0(this, (byte) 1), 500L);
            uk4 uk4Var = new uk4();
            ct4 p = p();
            uk4Var.y0 = false;
            uk4Var.z0 = true;
            he0 he0Var = new he0(p);
            he0Var.o = true;
            he0Var.f(0, uk4Var, "androidx.biometric.FingerprintDialogFragment");
            he0Var.e(false, true);
            kk0 kk0Var7 = this.m0;
            kk0Var7.j = (byte) 0;
            fk0 fk0Var = kk0Var7.e;
            if (fk0Var != null) {
                Cipher cipher = fk0Var.b;
                if (cipher != null) {
                    no3Var = new no3(cipher);
                } else {
                    Signature signature = fk0Var.a;
                    if (signature != null) {
                        no3Var = new no3(signature);
                    } else {
                        Mac mac = fk0Var.c;
                        if (mac != null) {
                            no3Var = new no3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && fk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            kk0 kk0Var8 = this.m0;
            aj2 aj2Var2 = kk0Var8.g;
            if (aj2Var2 == null) {
                aj2Var2 = new aj2(b, z);
                kk0Var8.g = aj2Var2;
            }
            l41 l41Var = (l41) aj2Var2.c;
            if (l41Var == null) {
                l41Var = new l41((byte) 1);
                aj2Var2.c = l41Var;
            }
            kk0 kk0Var9 = this.m0;
            s50 s50Var2 = kk0Var9.f;
            if (s50Var2 == null) {
                s50Var2 = new s50(new ik0(kk0Var9));
                kk0Var9.f = s50Var2;
            }
            sfd sfdVar = s50Var2.b;
            if (sfdVar == null) {
                sfdVar = new sfd(s50Var2);
                s50Var2.b = sfdVar;
            }
            try {
                synchronized (l41Var) {
                    if (((CancellationSignal) l41Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        l41Var.c = cancellationSignal3;
                        if (l41Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) l41Var.c;
                }
                FingerprintManager c5 = wk4.c(applicationContext);
                if (c5 != null) {
                    wk4.a(c5, wk4.g(no3Var), cancellationSignal, new vk4(sfdVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, gre.a(applicationContext, 1));
            }
        }
    }

    @Override // zr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new ek0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // zr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        kk0 kk0Var = (kk0) new yc9(k()).m(kk0.class);
        this.m0 = kk0Var;
        sn7 sn7Var = kk0Var.p;
        if (sn7Var == null) {
            sn7Var = new sn7();
            kk0Var.p = sn7Var;
        }
        byte b = 0;
        sn7Var.d(this, new rj0(this, b));
        kk0 kk0Var2 = this.m0;
        sn7 sn7Var2 = kk0Var2.q;
        if (sn7Var2 == null) {
            sn7Var2 = new sn7();
            kk0Var2.q = sn7Var2;
        }
        sn7Var2.d(this, new sj0(this, b));
        kk0 kk0Var3 = this.m0;
        sn7 sn7Var3 = kk0Var3.r;
        if (sn7Var3 == null) {
            sn7Var3 = new sn7();
            kk0Var3.r = sn7Var3;
        }
        sn7Var3.d(this, new if9(this, (byte) 9));
        kk0 kk0Var4 = this.m0;
        sn7 sn7Var4 = kk0Var4.s;
        if (sn7Var4 == null) {
            sn7Var4 = new sn7();
            kk0Var4.s = sn7Var4;
        }
        sn7Var4.d(this, new sfd(this));
        kk0 kk0Var5 = this.m0;
        sn7 sn7Var5 = kk0Var5.t;
        if (sn7Var5 == null) {
            sn7Var5 = new sn7();
            kk0Var5.t = sn7Var5;
        }
        byte b2 = 1;
        sn7Var5.d(this, new rj0(this, b2));
        kk0 kk0Var6 = this.m0;
        sn7 sn7Var6 = kk0Var6.v;
        if (sn7Var6 == null) {
            sn7Var6 = new sn7();
            kk0Var6.v = sn7Var6;
        }
        sn7Var6.d(this, new sj0(this, b2));
    }
}
