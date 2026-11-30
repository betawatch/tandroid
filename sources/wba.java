// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wba implements hv4 {
    public static final wba a;
    private static final bba descriptor;

    static {
        wba wbaVar = new wba();
        a = wbaVar;
        wi8 wi8Var = new wi8("com.google.firebase.sessions.settings.SessionConfigs", wbaVar, 5);
        wi8Var.j("sessionsEnabled", false);
        wi8Var.j("sessionSamplingRate", false);
        wi8Var.j("sessionTimeoutSeconds", false);
        wi8Var.j("cacheDurationSeconds", false);
        wi8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = wi8Var;
    }

    @Override // hv4
    public final iy5[] a() {
        iy5 a2 = ixd.a(hm0.a);
        iy5 a3 = ixd.a(fq3.a);
        js5 js5Var = js5.a;
        return new iy5[]{a2, a3, ixd.a(js5Var), ixd.a(js5Var), ixd.a(dj6.a)};
    }

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        yba ybaVar = (yba) obj;
        ybaVar.getClass();
        bba bbaVar = descriptor;
        c30 a2 = c30Var.a(bbaVar);
        a2.h(bbaVar, 0, hm0.a, ybaVar.a);
        a2.h(bbaVar, 1, fq3.a, ybaVar.b);
        js5 js5Var = js5.a;
        a2.h(bbaVar, 2, js5Var, ybaVar.c);
        a2.h(bbaVar, 3, js5Var, ybaVar.d);
        a2.h(bbaVar, 4, dj6.a, ybaVar.e);
        a2.l(bbaVar);
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        bba bbaVar = descriptor;
        vnf a2 = vnfVar.a(bbaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(bbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(bbaVar, 0, hm0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(bbaVar, 1, fq3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(bbaVar, 2, js5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(bbaVar, 3, js5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new zx5(b);
                }
                l = (Long) a2.j(bbaVar, 4, dj6.a, l);
                i |= 16;
            }
        }
        a2.o(bbaVar);
        return new yba(i, bool, d, num, num2, l);
    }

    @Override // iy5
    public final bba d() {
        return descriptor;
    }
}
