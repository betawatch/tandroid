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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xk0 {
    public final wk0 a;
    public final BiometricManager b;
    public final f63 c;

    public xk0(wk0 wk0Var) {
        Context context = wk0Var.a;
        this.a = wk0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? uk0.b(context) : null;
        this.c = i <= 29 ? new f63(context) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return vk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!a2h.c(i)) {
            return -2;
        }
        if (i != 0) {
            wk0 wk0Var = this.a;
            Context context = wk0Var.a;
            if (f16.a(context) != null) {
                int i4 = 0;
                if (a2h.b(i)) {
                    KeyguardManager a = f16.a(context);
                    return a == null ? false : f16.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !u08.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = f16.a(wk0Var.a);
                    return !(a2 == null ? false : f16.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & ws7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return uk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = uk0.c();
                if (c != null && (b = trh.b(trh.a())) != null) {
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
                    i3 = uk0.a(biometricManager3);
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
                KeyguardManager a3 = f16.a(wk0Var.a);
                if (!(a3 == null ? false : f16.b(a3))) {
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
        f63 f63Var = this.c;
        if (f63Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = f63Var.a;
        FingerprintManager c = lk4.c(context);
        if (c == null || !lk4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = lk4.c(context);
        return (c2 == null || !lk4.d(c2)) ? 11 : 0;
    }
}
