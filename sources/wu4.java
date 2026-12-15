// default package

import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class wu4 {
    public static final vu4 a = vu4.a;

    public static vu4 a(dt4 dt4Var) {
        while (dt4Var != null) {
            if (dt4Var.t()) {
                dt4Var.p();
            }
            dt4Var = dt4Var.N;
        }
        return a;
    }

    public static void b(mu4 mu4Var) {
        if (hu4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(mu4Var.a.getClass().getName()), mu4Var);
        }
    }

    public static final void c(dt4 dt4Var, String str) {
        str.getClass();
        b(new mu4(dt4Var, "Attempting to reuse fragment " + dt4Var + " with previous ID " + str));
        a(dt4Var).getClass();
    }
}
