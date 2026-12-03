// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class wea implements ux4 {
    public static final wea a;
    private static final bea descriptor;

    static {
        wea weaVar = new wea();
        a = weaVar;
        am8 am8Var = new am8("com.google.firebase.sessions.settings.SessionConfigs", weaVar, 5);
        am8Var.j("sessionsEnabled", false);
        am8Var.j("sessionSamplingRate", false);
        am8Var.j("sessionTimeoutSeconds", false);
        am8Var.j("cacheDurationSeconds", false);
        am8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = am8Var;
    }

    @Override // ux4
    public final e16[] a() {
        e16 a2 = k1e.a(fn0.a);
        e16 a3 = k1e.a(xr3.a);
        fv5 fv5Var = fv5.a;
        return new e16[]{a2, a3, k1e.a(fv5Var), k1e.a(fv5Var), k1e.a(am6.a)};
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        yea yeaVar = (yea) obj;
        yeaVar.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
        a2.h(beaVar, 0, fn0.a, yeaVar.a);
        a2.h(beaVar, 1, xr3.a, yeaVar.b);
        fv5 fv5Var = fv5.a;
        a2.h(beaVar, 2, fv5Var, yeaVar.c);
        a2.h(beaVar, 3, fv5Var, yeaVar.d);
        a2.h(beaVar, 4, am6.a, yeaVar.e);
        a2.l(beaVar);
    }

    @Override // e16
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(beaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(beaVar, 0, fn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(beaVar, 1, xr3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(beaVar, 2, fv5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(beaVar, 3, fv5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new v06(b);
                }
                l = (Long) a2.j(beaVar, 4, am6.a, l);
                i |= 16;
            }
        }
        a2.o(beaVar);
        return new yea(i, bool, d, num, num2, l);
    }

    @Override // e16
    public final bea d() {
        return descriptor;
    }
}
