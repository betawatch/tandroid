// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw8 implements yy4 {
    public static final yw8 a;
    private static final lha descriptor;

    static {
        yw8 yw8Var = new yw8();
        a = yw8Var;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.ProcessData", yw8Var, 2);
        lp8Var.j("pid", false);
        lp8Var.j("uuid", false);
        descriptor = lp8Var;
    }

    @Override // yy4
    public final r36[] a() {
        return new r36[]{qx5.a, vmb.a};
    }

    @Override // r36
    public final void b(k40 k40Var, Object obj) {
        ax8 ax8Var = (ax8) obj;
        ax8Var.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        int i = ax8Var.a;
        a2.c(lhaVar, 0);
        a2.d(i);
        String str = ax8Var.b;
        str.getClass();
        a2.c(lhaVar, 1);
        a2.k(str);
        a2.l(lhaVar);
    }

    @Override // r36
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(lhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(lhaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new i36(b);
                }
                str = a2.n(lhaVar, 1);
                i |= 2;
            }
        }
        a2.o(lhaVar);
        return new ax8(i, i2, str);
    }

    @Override // r36
    public final lha d() {
        return descriptor;
    }
}
