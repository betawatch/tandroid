// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class zs8 implements yw4 {
    public static final zs8 a;
    private static final mda descriptor;

    static {
        zs8 zs8Var = new zs8();
        a = zs8Var;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.ProcessData", zs8Var, 2);
        kl8Var.j("pid", false);
        kl8Var.j("uuid", false);
        descriptor = kl8Var;
    }

    @Override // yw4
    public final i06[] a() {
        return new i06[]{ju5.a, eib.a};
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        bt8 bt8Var = (bt8) obj;
        bt8Var.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        int i = bt8Var.a;
        a2.c(mdaVar, 0);
        a2.d(i);
        String str = bt8Var.b;
        str.getClass();
        a2.c(mdaVar, 1);
        a2.k(str);
        a2.l(mdaVar);
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(mdaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(mdaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new zz5(b);
                }
                str = a2.n(mdaVar, 1);
                i |= 2;
            }
        }
        a2.o(mdaVar);
        return new bt8(i, i2, str);
    }

    @Override // i06
    public final mda d() {
        return descriptor;
    }
}
