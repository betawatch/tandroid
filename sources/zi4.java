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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zi4 implements OnFailureListener, eq2, ika, jka, wu4, gv4, wv4, i25, Continuation, i65 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zi4(sq sqVar) {
        this.a = (byte) 27;
    }

    public static /* synthetic */ void e(Object obj, Object obj2) {
        throw new bdb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // i25
    public final void E(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, dja.A(f4, max, f2, 0.5f));
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        gj4 lambda$getComponents$0;
        nj4 components$lambda$0;
        uj4 components$lambda$02;
        xj4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(ll2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(ll2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(ll2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(ll2Var);
                return components$lambda$02;
        }
    }

    @Override // i65
    public final long a(ivd ivdVar) {
        return -(ivdVar.value - 1000000000);
    }

    @Override // jka
    public final void b(Object obj, float f) {
        jm4 jm4Var = (jm4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = jm4Var.g;
                jm4Var.F = f;
                layoutParams.x = (int) f;
                jm4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = jm4Var.g;
                jm4Var.G = f;
                layoutParams2.y = (int) f;
                jm4Var.v();
                break;
        }
    }

    @Override // gv4
    public final void c(Object obj, ev4 ev4Var, int[] iArr) {
        tu4.d((tu4) obj, ev4Var);
    }

    @Override // wu4
    public final boolean d(vp6 vp6Var) {
        byte b = this.a;
        return false;
    }

    @Override // ika
    public final float get(Object obj) {
        jm4 jm4Var = (jm4) obj;
        switch (this.a) {
            case 12:
                return jm4Var.F;
            default:
                return jm4Var.G;
        }
    }

    @Override // wv4
    public final Object j(Object obj) {
        mp6 mp6Var = tu4.p0;
        return 0;
    }

    @Override // i25
    public final long o() {
        return 0L;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            ld6.o("SERVICE_NOT_AVAILABLE");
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
            ld6.o("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            ld6.o(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        ld6.o("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ zi4(byte b) {
        this.a = b;
    }
}
