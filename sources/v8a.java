// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class v8a implements tv4 {
    public static final v8a a;
    private static final u7a descriptor;

    static {
        v8a v8aVar = new v8a();
        a = v8aVar;
        kj8 kj8Var = new kj8("com.google.firebase.sessions.SessionDetails", v8aVar, 4);
        kj8Var.j("sessionId", false);
        kj8Var.j("firstSessionId", false);
        kj8Var.j("sessionIndex", false);
        kj8Var.j("sessionStartTimestampUs", false);
        descriptor = kj8Var;
    }

    @Override // tv4
    public final ry5[] a() {
        nab nabVar = nab.a;
        return new ry5[]{nabVar, nabVar, bt5.a, wj6.a};
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        x8a x8aVar = (x8a) obj;
        x8aVar.getClass();
        u7a u7aVar = descriptor;
        x40 a2 = x40Var.a(u7aVar);
        String str = x8aVar.a;
        str.getClass();
        a2.c(u7aVar, 0);
        a2.k(str);
        String str2 = x8aVar.b;
        str2.getClass();
        a2.c(u7aVar, 1);
        a2.k(str2);
        int i = x8aVar.c;
        a2.c(u7aVar, 2);
        a2.d(i);
        a2.f(u7aVar, 3, x8aVar.d);
        a2.l(u7aVar);
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        u7a u7aVar = descriptor;
        gti a2 = gtiVar.a(u7aVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(u7aVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(u7aVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(u7aVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.e(u7aVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new iy5(b);
                }
                j = a2.g(u7aVar, 3);
                i |= 8;
            }
        }
        a2.o(u7aVar);
        return new x8a(i, str, str2, i2, j);
    }

    @Override // ry5
    public final u7a d() {
        return descriptor;
    }
}
