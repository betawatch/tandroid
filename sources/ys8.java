// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ys8 implements zw4 {
    public static final ys8 a;
    private static final lda descriptor;

    static {
        ys8 ys8Var = new ys8();
        a = ys8Var;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.ProcessData", ys8Var, 2);
        jl8Var.j("pid", false);
        jl8Var.j("uuid", false);
        descriptor = jl8Var;
    }

    @Override // zw4
    public final j06[] a() {
        return new j06[]{ku5.a, dib.a};
    }

    @Override // j06
    public final void b(m30 m30Var, Object obj) {
        at8 at8Var = (at8) obj;
        at8Var.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        int i = at8Var.a;
        a2.c(ldaVar, 0);
        a2.d(i);
        String str = at8Var.b;
        str.getClass();
        a2.c(ldaVar, 1);
        a2.k(str);
        a2.l(ldaVar);
    }

    @Override // j06
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(ldaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(ldaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new a06(b);
                }
                str = a2.n(ldaVar, 1);
                i |= 2;
            }
        }
        a2.o(ldaVar);
        return new at8(i, i2, str);
    }

    @Override // j06
    public final lda d() {
        return descriptor;
    }
}
