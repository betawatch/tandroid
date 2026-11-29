// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class x0f {
    public static void a(td9 td9Var, wqb wqbVar) {
        td9Var.p(brb.v0(brb.Fi, wqbVar), wqbVar != null ? wqbVar.a() : brb.I.o());
    }

    public static int b(ml0 ml0Var) {
        if (ml0Var == null) {
            return 0;
        }
        return c(ml0Var) + (Math.max(0, ml0Var.c) > 0 ? hm.L(bq1.h(r4, 1, 24, 28)) : 0);
    }

    public static int c(ml0 ml0Var) {
        if ((ml0Var == null ? 0 : ml0Var.k.size()) <= 0) {
            return 0;
        }
        return hm.L(((r1 - 1) << 4) + 12);
    }

    public static int d(ml0 ml0Var) {
        if ((ml0Var == null ? 0 : ml0Var.k.size()) <= 0) {
            return 0;
        }
        return hm.L(((r1 - 1) << 4) + 8);
    }
}
