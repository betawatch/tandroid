// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vea implements sx4 {
    public static final vea a;
    private static final aea descriptor;

    static {
        vea veaVar = new vea();
        a = veaVar;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.settings.SessionConfigs", veaVar, 5);
        zl8Var.j("sessionsEnabled", false);
        zl8Var.j("sessionSamplingRate", false);
        zl8Var.j("sessionTimeoutSeconds", false);
        zl8Var.j("cacheDurationSeconds", false);
        zl8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = zl8Var;
    }

    @Override // sx4
    public final c16[] a() {
        c16 a2 = k1e.a(en0.a);
        c16 a3 = k1e.a(wr3.a);
        dv5 dv5Var = dv5.a;
        return new c16[]{a2, a3, k1e.a(dv5Var), k1e.a(dv5Var), k1e.a(yl6.a)};
    }

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        xea xeaVar = (xea) obj;
        xeaVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        a2.h(aeaVar, 0, en0.a, xeaVar.a);
        a2.h(aeaVar, 1, wr3.a, xeaVar.b);
        dv5 dv5Var = dv5.a;
        a2.h(aeaVar, 2, dv5Var, xeaVar.c);
        a2.h(aeaVar, 3, dv5Var, xeaVar.d);
        a2.h(aeaVar, 4, yl6.a, xeaVar.e);
        a2.l(aeaVar);
    }

    @Override // c16
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(aeaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(aeaVar, 0, en0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(aeaVar, 1, wr3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(aeaVar, 2, dv5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(aeaVar, 3, dv5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new t06(b);
                }
                l = (Long) a2.j(aeaVar, 4, yl6.a, l);
                i |= 16;
            }
        }
        a2.o(aeaVar);
        return new xea(i, bool, d, num, num2, l);
    }

    @Override // c16
    public final aea d() {
        return descriptor;
    }
}
