// default package

import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class wr4 {
    public static final vr4 a = vr4.a;

    public static vr4 a(eq4 eq4Var) {
        while (eq4Var != null) {
            if (eq4Var.t()) {
                eq4Var.p();
            }
            eq4Var = eq4Var.N;
        }
        return a;
    }

    public static void b(mr4 mr4Var) {
        if (hr4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(mr4Var.a.getClass().getName()), mr4Var);
        }
    }

    public static final void c(eq4 eq4Var, String str) {
        str.getClass();
        b(new mr4(eq4Var, "Attempting to reuse fragment " + eq4Var + " with previous ID " + str));
        a(eq4Var).getClass();
    }
}
