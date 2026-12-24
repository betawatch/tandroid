// default package

import android.util.Log;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class wu4 {
    public static final vu4 a = vu4.a;

    public static vu4 a(et4 et4Var) {
        while (et4Var != null) {
            if (et4Var.t()) {
                et4Var.p();
            }
            et4Var = et4Var.N;
        }
        return a;
    }

    public static void b(mu4 mu4Var) {
        if (hu4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(mu4Var.a.getClass().getName()), mu4Var);
        }
    }

    public static final void c(et4 et4Var, String str) {
        str.getClass();
        b(new mu4(et4Var, "Attempting to reuse fragment " + et4Var + " with previous ID " + str));
        a(et4Var).getClass();
    }
}
