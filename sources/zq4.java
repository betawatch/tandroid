// default package

import android.graphics.Matrix;
import android.os.Bundle;
import android.util.Log;
import android.view.WindowManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.pnv.internal.FirebasePhoneNumberVerificationRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zq4 implements OnFailureListener, dv2, e4b, f4b, e35, p35, f45, ya5, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ zq4(dr drVar) {
        this.a = (byte) 28;
    }

    public static /* synthetic */ void d(Object obj, Object obj2) {
        throw new dyb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // ya5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, uwb.B(f4, max, f2, 0.5f));
    }

    @Override // p35
    public final void a(Object obj, n35 n35Var, int[] iArr) {
        b35.d((b35) obj, n35Var);
    }

    @Override // f4b
    public final void b(Object obj, float f) {
        lu4 lu4Var = (lu4) obj;
        switch (this.a) {
            case 14:
                WindowManager.LayoutParams layoutParams = lu4Var.g;
                lu4Var.F = f;
                layoutParams.x = (int) f;
                lu4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = lu4Var.g;
                lu4Var.G = f;
                layoutParams2.y = (int) f;
                lu4Var.v();
                break;
        }
    }

    @Override // e35
    public final boolean c(f17 f17Var) {
        byte b = this.a;
        return false;
    }

    @Override // ya5
    public final long g() {
        return 0L;
    }

    @Override // e4b
    public final float get(Object obj) {
        lu4 lu4Var = (lu4) obj;
        switch (this.a) {
            case 13:
                return lu4Var.F;
            default:
                return lu4Var.G;
        }
    }

    @Override // f45
    public final Object k(Object obj) {
        v07 v07Var = b35.p0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            av3.d("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            av3.d("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            av3.d(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        av3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        gr4 lambda$getComponents$0;
        nr4 components$lambda$0;
        ur4 components$lambda$02;
        xr4 components$lambda$1;
        switch (this.a) {
            case 6:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(iq2Var);
                return lambda$getComponents$0;
            case 7:
            case 9:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(iq2Var);
                return components$lambda$1;
            case 8:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(iq2Var);
                return components$lambda$0;
            case 10:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(iq2Var);
                return components$lambda$02;
        }
    }

    public /* synthetic */ zq4(byte b) {
        this.a = b;
    }
}
