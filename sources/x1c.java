// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class x1c implements dz4 {
    public static final x1c a;
    private static final rha descriptor;

    static {
        x1c x1cVar = new x1c();
        a = x1cVar;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.Time", x1cVar, 3);
        rp8Var.j("ms", false);
        rp8Var.j("us", true);
        rp8Var.j("seconds", true);
        descriptor = rp8Var;
    }

    @Override // dz4
    public final w36[] a() {
        vo6 vo6Var = vo6.a;
        return new w36[]{vo6Var, vo6Var, vo6Var};
    }

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        z1c z1cVar = (z1c) obj;
        z1cVar.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        long j = z1cVar.a;
        long j2 = z1cVar.c;
        long j3 = z1cVar.b;
        a2.f(rhaVar, 0, j);
        if (a2.p(rhaVar) || j3 != j * 1000) {
            a2.f(rhaVar, 1, j3);
        }
        if (a2.p(rhaVar) || j2 != j / 1000) {
            a2.f(rhaVar, 2, j2);
        }
        a2.l(rhaVar);
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(rhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(rhaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(rhaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new n36(b);
                }
                j3 = a2.h(rhaVar, 2);
                i |= 4;
            }
        }
        a2.o(rhaVar);
        return new z1c(i, j, j2, j3);
    }

    @Override // w36
    public final rha d() {
        return descriptor;
    }
}
