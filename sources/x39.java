// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x39 implements e35 {
    public static final x39 a;
    private static final opa descriptor;

    static {
        x39 x39Var = new x39();
        a = x39Var;
        iw8 iw8Var = new iw8("com.google.firebase.sessions.ProcessData", x39Var, 2);
        iw8Var.j("pid", false);
        iw8Var.j("uuid", false);
        descriptor = iw8Var;
    }

    @Override // e35
    public final a96[] a() {
        return new a96[]{y26.a, zub.a};
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        z39 z39Var = (z39) obj;
        z39Var.getClass();
        opa opaVar = descriptor;
        u40 a2 = u40Var.a(opaVar);
        int i = z39Var.a;
        a2.c(opaVar, 0);
        a2.d(i);
        String str = z39Var.b;
        str.getClass();
        a2.c(opaVar, 1);
        a2.k(str);
        a2.l(opaVar);
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        opa opaVar = descriptor;
        i6g a2 = i6gVar.a(opaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(opaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(opaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new r86(b);
                }
                str = a2.n(opaVar, 1);
                i |= 2;
            }
        }
        a2.o(opaVar);
        return new z39(i, i2, str);
    }

    @Override // a96
    public final opa d() {
        return descriptor;
    }
}
