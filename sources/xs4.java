// default package

import android.util.Log;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
