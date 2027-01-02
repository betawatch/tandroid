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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vk0 {
    public final mm9 a;
    public final BiometricManager b;
    public final b23 c;

    public vk0(mm9 mm9Var) {
        Context context = (Context) mm9Var.b;
        this.a = mm9Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? tk0.b(context) : null;
        this.c = i <= 29 ? new b23(context, false) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return uk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!t1h.c(i)) {
            return -2;
        }
        if (i != 0) {
            mm9 mm9Var = this.a;
            Context context = (Context) mm9Var.b;
            if (dz5.a(context) != null) {
                int i4 = 0;
                if (t1h.b(i)) {
                    KeyguardManager a = dz5.a(context);
                    return a == null ? false : dz5.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !ey7.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = dz5.a((Context) mm9Var.b);
                    return !(a2 == null ? false : dz5.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & jq7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return tk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = tk0.c();
                if (c != null && (b = srh.b(srh.a())) != null) {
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
                    i3 = tk0.a(biometricManager3);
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
                KeyguardManager a3 = dz5.a((Context) mm9Var.b);
                if (!(a3 == null ? false : dz5.b(a3))) {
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
        b23 b23Var = this.c;
        if (b23Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = b23Var.a;
        FingerprintManager c = ri4.c(context);
        if (c == null || !ri4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = ri4.c(context);
        return (c2 == null || !ri4.d(c2)) ? 11 : 0;
    }
}
