// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zv8 implements ky4 {
    public static final zv8 a;
    private static final gga descriptor;

    static {
        zv8 zv8Var = new zv8();
        a = zv8Var;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.ProcessData", zv8Var, 2);
        lo8Var.j("pid", false);
        lo8Var.j("uuid", false);
        descriptor = lo8Var;
    }

    @Override // ky4
    public final v26[] a() {
        return new v26[]{uw5.a, jlb.a};
    }

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        bw8 bw8Var = (bw8) obj;
        bw8Var.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        int i = bw8Var.a;
        a2.c(ggaVar, 0);
        a2.d(i);
        String str = bw8Var.b;
        str.getClass();
        a2.c(ggaVar, 1);
        a2.k(str);
        a2.l(ggaVar);
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(ggaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                i2 = b.e(ggaVar, 0);
                i |= 1;
            } else {
                if (c != 1) {
                    throw new m26(c);
                }
                str = b.n(ggaVar, 1);
                i |= 2;
            }
        }
        b.o(ggaVar);
        return new bw8(i, i2, str);
    }

    @Override // v26
    public final gga d() {
        return descriptor;
    }
}
