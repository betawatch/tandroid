// default package

import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ys4 {
    public static final xs4 a = xs4.a;

    public static xs4 a(gr4 gr4Var) {
        while (gr4Var != null) {
            if (gr4Var.t()) {
                gr4Var.p();
            }
            gr4Var = gr4Var.N;
        }
        return a;
    }

    public static void b(os4 os4Var) {
        if (js4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(os4Var.a.getClass().getName()), os4Var);
        }
    }

    public static final void c(gr4 gr4Var, String str) {
        str.getClass();
        b(new os4(gr4Var, "Attempting to reuse fragment " + gr4Var + " with previous ID " + str));
        a(gr4Var).getClass();
    }
}
