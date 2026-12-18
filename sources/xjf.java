// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class xjf {
    public static void a(ar9 ar9Var, f6c f6cVar) {
        ar9Var.p(j6c.u0(j6c.xi, f6cVar), f6cVar != null ? f6cVar.a() : j6c.I.o());
    }

    public static int b(mm0 mm0Var) {
        if (mm0Var == null) {
            return 0;
        }
        return c(mm0Var) + (Math.max(0, mm0Var.c) > 0 ? cm.M(fr1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(mm0 mm0Var) {
        if ((mm0Var == null ? 0 : mm0Var.k.size()) <= 0) {
            return 0;
        }
        return cm.M(((r1 - 1) << 4) + 12);
    }

    public static int d(mm0 mm0Var) {
        if ((mm0Var == null ? 0 : mm0Var.k.size()) <= 0) {
            return 0;
        }
        return cm.M(((r1 - 1) << 4) + 8);
    }
}
