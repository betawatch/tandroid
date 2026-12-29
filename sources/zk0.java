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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class zk0 extends au4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public kl0 p0;

    @Override // au4
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && lug.b(this.p0.c())) {
            kl0 kl0Var = this.p0;
            kl0Var.o = true;
            this.o0.postDelayed(new yk0(kl0Var, (byte) 2), 250L);
        }
    }

    @Override // au4
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT >= 29 || this.p0.m) {
            return;
        }
        du4 k = k();
        if (k == null || !k.isChangingConfigurations()) {
            O(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        if (i == 3 || !this.p0.o) {
            if (S()) {
                this.p0.j = i;
                if (i == 1) {
                    V(10, fnh.a(n(), 10));
                }
            }
            kl0 kl0Var = this.p0;
            gj2 gj2Var = kl0Var.g;
            if (gj2Var == null) {
                gj2Var = new gj2((byte) 14, false);
                kl0Var.g = gj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) gj2Var.b;
            if (cancellationSignal != null) {
                try {
                    nc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                gj2Var.b = null;
            }
            f51 f51Var = (f51) gj2Var.c;
            if (f51Var != null) {
                try {
                    f51Var.i();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                gj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            jf0 jf0Var = new jf0(p());
            jf0Var.h(this);
            jf0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    kl0 kl0Var = this.p0;
                    kl0Var.n = true;
                    this.o0.postDelayed(new yk0(kl0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            cv4 p = p();
            wm4 wm4Var = (wm4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (wm4Var != null) {
                if (wm4Var.t()) {
                    wm4Var.O(false);
                    return;
                }
                jf0 jf0Var = new jf0(p);
                jf0Var.h(wm4Var);
                jf0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && lug.b(this.p0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            du4 k = k();
            if (k != null && this.p0.e != null) {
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
            return n == null || n.getPackageManager() == null || !e58.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        du4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = q46.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        kl0 kl0Var = this.p0;
        gl0 gl0Var = kl0Var.d;
        String str = gl0Var != null ? gl0Var.a : null;
        kl0Var.getClass();
        gl0 gl0Var2 = this.p0.d;
        Intent a2 = tk0.a(a, str, gl0Var2 != null ? gl0Var2.b : null);
        if (a2 == null) {
            U(14, q(R.string.generic_error_no_device_credential));
            return;
        }
        this.p0.m = true;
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
        kl0 kl0Var = this.p0;
        if (kl0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!kl0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        kl0Var.l = false;
        Executor executor = kl0Var.b;
        if (executor == null) {
            executor = new xk0((byte) 1);
        }
        executor.execute(new pk0(this, i, charSequence, (byte) 0));
    }

    public final void W(el0 el0Var) {
        kl0 kl0Var = this.p0;
        if (kl0Var.l) {
            boolean z = false;
            kl0Var.l = false;
            Executor executor = kl0Var.b;
            if (executor == null) {
                executor = new xk0((byte) 1);
            }
            executor.execute(new ay4((Object) this, (Object) el0Var, z, (byte) 3));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(R.string.default_error_msg);
        }
        this.p0.d(2);
        kl0 kl0Var = this.p0;
        mr7 mr7Var = kl0Var.y;
        if (mr7Var == null) {
            mr7Var = new mr7();
            kl0Var.y = mr7Var;
        }
        kl0.f(mr7Var, charSequence);
    }

    public final void Y() {
        int i;
        CancellationSignal cancellationSignal;
        if (this.p0.k) {
            return;
        }
        if (n() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        kl0 kl0Var = this.p0;
        byte b = 1;
        kl0Var.k = true;
        kl0Var.l = true;
        byte b2 = 14;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        cl2 cl2Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = uk0.d(K().getApplicationContext());
            kl0 kl0Var2 = this.p0;
            gl0 gl0Var = kl0Var2.d;
            String str2 = gl0Var != null ? gl0Var.a : null;
            kl0Var2.getClass();
            gl0 gl0Var2 = this.p0.d;
            String str3 = gl0Var2 != null ? gl0Var2.b : null;
            if (str2 != null) {
                uk0.g(d, str2);
            }
            if (str3 != null) {
                uk0.e(d, str3);
            }
            kl0 kl0Var3 = this.p0;
            String str4 = kl0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                gl0 gl0Var3 = kl0Var3.d;
                if (gl0Var3 != null && (str = gl0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new xk0((byte) 1);
                }
                kl0 kl0Var4 = this.p0;
                jl0 jl0Var = kl0Var4.h;
                if (jl0Var == null) {
                    jl0Var = new jl0(kl0Var4);
                    kl0Var4.h = jl0Var;
                }
                uk0.f(d, str, executor, jl0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                gl0 gl0Var4 = this.p0.d;
                vk0.a(d, true);
            }
            int c = this.p0.c();
            if (i2 >= 30) {
                wk0.a(d, c);
            } else if (i2 >= 29) {
                vk0.b(d, lug.b(c));
            }
            BiometricPrompt c2 = uk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b3 = mjh.b(this.p0.e);
            kl0 kl0Var5 = this.p0;
            gj2 gj2Var = kl0Var5.g;
            if (gj2Var == null) {
                gj2Var = new gj2(b2, z);
                kl0Var5.g = gj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) gj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = nc1.b();
                gj2Var.b = cancellationSignal2;
            }
            xk0 xk0Var = new xk0((byte) 0);
            kl0 kl0Var6 = this.p0;
            x60 x60Var = kl0Var6.f;
            if (x60Var == null) {
                x60Var = new x60(new il0(kl0Var6));
                kl0Var6.f = x60Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = x60Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = u60.a(x60Var.c);
                x60Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b3 == null) {
                    uk0.b(c2, cancellationSignal2, xk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    uk0.a(c2, b3, cancellationSignal2, xk0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = ym4.c(applicationContext);
        if (c3 == null || !ym4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = ym4.c(applicationContext);
            i = (c4 == null || !ym4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, fnh.a(applicationContext, i));
            return;
        }
        if (t()) {
            this.p0.u = true;
            String str5 = Build.MODEL;
            if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                for (String str6 : applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                    if (str5.startsWith(str6)) {
                        break;
                    }
                }
            }
            this.o0.postDelayed(new qk0(this, (byte) 1), 500L);
            wm4 wm4Var = new wm4();
            cv4 p = p();
            wm4Var.B0 = false;
            wm4Var.C0 = true;
            jf0 jf0Var = new jf0(p);
            jf0Var.o = true;
            jf0Var.f(0, wm4Var, "androidx.biometric.FingerprintDialogFragment");
            jf0Var.e(false, true);
            kl0 kl0Var7 = this.p0;
            kl0Var7.j = (byte) 0;
            fl0 fl0Var = kl0Var7.e;
            if (fl0Var != null) {
                Cipher cipher = fl0Var.b;
                if (cipher != null) {
                    cl2Var = new cl2(cipher);
                } else {
                    Signature signature = fl0Var.a;
                    if (signature != null) {
                        cl2Var = new cl2(signature);
                    } else {
                        Mac mac = fl0Var.c;
                        if (mac != null) {
                            cl2Var = new cl2(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && fl0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            kl0 kl0Var8 = this.p0;
            gj2 gj2Var2 = kl0Var8.g;
            if (gj2Var2 == null) {
                gj2Var2 = new gj2(b2, z);
                kl0Var8.g = gj2Var2;
            }
            f51 f51Var = (f51) gj2Var2.c;
            if (f51Var == null) {
                f51Var = new f51(b);
                gj2Var2.c = f51Var;
            }
            kl0 kl0Var9 = this.p0;
            x60 x60Var2 = kl0Var9.f;
            if (x60Var2 == null) {
                x60Var2 = new x60(new il0(kl0Var9));
                kl0Var9.f = x60Var2;
            }
            sw9 sw9Var = x60Var2.b;
            if (sw9Var == null) {
                sw9Var = new sw9((Object) x60Var2, (byte) 8);
                x60Var2.b = sw9Var;
            }
            try {
                synchronized (f51Var) {
                    if (((CancellationSignal) f51Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        f51Var.c = cancellationSignal3;
                        if (f51Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) f51Var.c;
                }
                FingerprintManager c5 = ym4.c(applicationContext);
                if (c5 != null) {
                    ym4.a(c5, ym4.g(cl2Var), cancellationSignal, new xm4(sw9Var));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, fnh.a(applicationContext, 1));
            }
        }
    }

    @Override // au4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.p0.m = false;
            if (i2 == -1) {
                W(new el0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // au4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        kl0 kl0Var = (kl0) new hj8(k()).L1(kl0.class);
        this.p0 = kl0Var;
        mr7 mr7Var = kl0Var.p;
        if (mr7Var == null) {
            mr7Var = new mr7();
            kl0Var.p = mr7Var;
        }
        byte b = 0;
        mr7Var.d(this, new rk0(this, b));
        kl0 kl0Var2 = this.p0;
        mr7 mr7Var2 = kl0Var2.q;
        if (mr7Var2 == null) {
            mr7Var2 = new mr7();
            kl0Var2.q = mr7Var2;
        }
        mr7Var2.d(this, new sk0(this, b));
        kl0 kl0Var3 = this.p0;
        mr7 mr7Var3 = kl0Var3.r;
        if (mr7Var3 == null) {
            mr7Var3 = new mr7();
            kl0Var3.r = mr7Var3;
        }
        mr7Var3.d(this, new sw9((Object) this, (byte) 10));
        kl0 kl0Var4 = this.p0;
        mr7 mr7Var4 = kl0Var4.s;
        if (mr7Var4 == null) {
            mr7Var4 = new mr7();
            kl0Var4.s = mr7Var4;
        }
        mr7Var4.d(this, new j75((Object) this, (byte) 11));
        kl0 kl0Var5 = this.p0;
        mr7 mr7Var5 = kl0Var5.t;
        if (mr7Var5 == null) {
            mr7Var5 = new mr7();
            kl0Var5.t = mr7Var5;
        }
        byte b2 = 1;
        mr7Var5.d(this, new rk0(this, b2));
        kl0 kl0Var6 = this.p0;
        mr7 mr7Var6 = kl0Var6.v;
        if (mr7Var6 == null) {
            mr7Var6 = new mr7();
            kl0Var6.v = mr7Var6;
        }
        mr7Var6.d(this, new sk0(this, b2));
    }
}
