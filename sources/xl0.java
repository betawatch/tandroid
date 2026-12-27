// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xl0 {
    public final wl0 a;
    public final BiometricManager b;
    public final sq4 c;

    public xl0(wl0 wl0Var) {
        Context context = wl0Var.a;
        this.a = wl0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? ul0.b(context) : null;
        this.c = i <= 29 ? new sq4(context) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return vl0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!b0g.c(i)) {
            return -2;
        }
        if (i != 0) {
            wl0 wl0Var = this.a;
            Context context = wl0Var.a;
            if (ma6.a(context) != null) {
                int i4 = 0;
                if (b0g.b(i)) {
                    KeyguardManager a = ma6.a(context);
                    return a == null ? false : ma6.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !eb8.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = ma6.a(wl0Var.a);
                    return !(a2 == null ? false : ma6.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & e38.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return ul0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = ul0.c();
                if (c != null && (b = cpg.b(cpg.a())) != null) {
                    try {
                        Object invoke = c.invoke(this.b, b);
                        if (invoke instanceof Integer) {
                            return ((Integer) invoke).intValue();
                        }
                        Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
                    } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                        Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                    }
                }
                BiometricManager biometricManager3 = this.b;
                if (biometricManager3 == null) {
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                } else {
                    i3 = ul0.a(biometricManager3);
                }
                String str = Build.MODEL;
                if (Build.VERSION.SDK_INT < 30 && str != null) {
                    for (String str2 : context.getResources().getStringArray(R.array.assume_strong_biometrics_models)) {
                        if (str.equals(str2)) {
                            return i3;
                        }
                    }
                }
                if (i3 != 0) {
                    return i3;
                }
                KeyguardManager a3 = ma6.a(wl0Var.a);
                if (!(a3 == null ? false : ma6.b(a3))) {
                    i4 = b();
                } else if (b() != 0) {
                    i4 = -1;
                }
                return i4;
            }
        }
        return 12;
    }

    public final int b() {
        sq4 sq4Var = this.c;
        if (sq4Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = sq4Var.a;
        FingerprintManager c = rq4.c(context);
        if (c == null || !rq4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = rq4.c(context);
        return (c2 == null || !rq4.d(c2)) ? 11 : 0;
    }
}
