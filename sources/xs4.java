// default package

import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class xs4 {
    public static final ws4 a = ws4.a;

    public static ws4 a(fr4 fr4Var) {
        while (fr4Var != null) {
            if (fr4Var.t()) {
                fr4Var.p();
            }
            fr4Var = fr4Var.N;
        }
        return a;
    }

    public static void b(ns4 ns4Var) {
        if (is4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ns4Var.a.getClass().getName()), ns4Var);
        }
    }

    public static final void c(fr4 fr4Var, String str) {
        str.getClass();
        b(new ns4(fr4Var, "Attempting to reuse fragment " + fr4Var + " with previous ID " + str));
        a(fr4Var).getClass();
    }
}
