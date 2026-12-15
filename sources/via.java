// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class via implements az4 {
    public static final via a;
    private static final oha descriptor;

    static {
        via viaVar = new via();
        a = viaVar;
        op8 op8Var = new op8("com.google.firebase.sessions.SessionDetails", viaVar, 4);
        op8Var.j("sessionId", false);
        op8Var.j("firstSessionId", false);
        op8Var.j("sessionIndex", false);
        op8Var.j("sessionStartTimestampUs", false);
        descriptor = op8Var;
    }

    @Override // az4
    public final t36[] a() {
        cnb cnbVar = cnb.a;
        return new t36[]{cnbVar, cnbVar, sx5.a, so6.a};
    }

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        xia xiaVar = (xia) obj;
        xiaVar.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        String str = xiaVar.a;
        str.getClass();
        a2.c(ohaVar, 0);
        a2.k(str);
        String str2 = xiaVar.b;
        str2.getClass();
        a2.c(ohaVar, 1);
        a2.k(str2);
        int i = xiaVar.c;
        a2.c(ohaVar, 2);
        a2.d(i);
        a2.f(ohaVar, 3, xiaVar.d);
        a2.l(ohaVar);
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ohaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(ohaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(ohaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(ohaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new k36(b);
                }
                j = a2.h(ohaVar, 3);
                i |= 8;
            }
        }
        a2.o(ohaVar);
        return new xia(i, str, str2, i2, j);
    }

    @Override // t36
    public final oha d() {
        return descriptor;
    }
}
