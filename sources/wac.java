// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wac implements g45 {
    public static final wac a;
    private static final fqa descriptor;

    static {
        wac wacVar = new wac();
        a = wacVar;
        vw8 vw8Var = new vw8("com.google.firebase.sessions.Time", wacVar, 3);
        vw8Var.j("ms", false);
        vw8Var.j("us", true);
        vw8Var.j("seconds", true);
        descriptor = vw8Var;
    }

    @Override // g45
    public final fa6[] a() {
        iv6 iv6Var = iv6.a;
        return new fa6[]{iv6Var, iv6Var, iv6Var};
    }

    @Override // fa6
    public final void b(u50 u50Var, Object obj) {
        yac yacVar = (yac) obj;
        yacVar.getClass();
        fqa fqaVar = descriptor;
        u50 a2 = u50Var.a(fqaVar);
        long j = yacVar.a;
        long j2 = yacVar.c;
        long j3 = yacVar.b;
        a2.f(fqaVar, 0, j);
        if (a2.p(fqaVar) || j3 != j * 1000) {
            a2.f(fqaVar, 1, j3);
        }
        if (a2.p(fqaVar) || j2 != j / 1000) {
            a2.f(fqaVar, 2, j2);
        }
        a2.l(fqaVar);
    }

    @Override // fa6
    public final Object c(l7g l7gVar) {
        fqa fqaVar = descriptor;
        l7g a2 = l7gVar.a(fqaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(fqaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(fqaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(fqaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new w96(b);
                }
                j3 = a2.h(fqaVar, 2);
                i |= 4;
            }
        }
        a2.o(fqaVar);
        return new yac(i, j, j2, j3);
    }

    @Override // fa6
    public final fqa d() {
        return descriptor;
    }
}
