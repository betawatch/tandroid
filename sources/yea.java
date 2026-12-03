// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class yea implements sx4 {
    public static final yea a;
    private static final aea descriptor;

    static {
        yea yeaVar = new yea();
        a = yeaVar;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.SessionData", yeaVar, 3);
        zl8Var.j("sessionDetails", false);
        zl8Var.j("backgroundTime", true);
        zl8Var.j("processDataMap", true);
        descriptor = zl8Var;
    }

    @Override // sx4
    public final c16[] a() {
        return new c16[]{cfa.a, k1e.a(ixb.a), k1e.a((c16) afa.d[2].getValue())};
    }

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        afa afaVar = (afa) obj;
        afaVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        d66[] d66VarArr = afa.d;
        cfa cfaVar = cfa.a;
        efa efaVar = afaVar.a;
        Map map = afaVar.c;
        kxb kxbVar = afaVar.b;
        a2.i(aeaVar, 0, cfaVar, efaVar);
        if (a2.p(aeaVar) || kxbVar != null) {
            a2.h(aeaVar, 1, ixb.a, kxbVar);
        }
        if (a2.p(aeaVar) || map != null) {
            a2.h(aeaVar, 2, (c16) d66VarArr[2].getValue(), map);
        }
        a2.l(aeaVar);
    }

    @Override // c16
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        d66[] d66VarArr = afa.d;
        efa efaVar = null;
        boolean z = true;
        int i = 0;
        kxb kxbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(aeaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                efaVar = (efa) a2.k(aeaVar, 0, cfa.a, efaVar);
                i |= 1;
            } else if (b == 1) {
                kxbVar = (kxb) a2.j(aeaVar, 1, ixb.a, kxbVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new t06(b);
                }
                map = (Map) a2.j(aeaVar, 2, (c16) d66VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(aeaVar);
        return new afa(i, efaVar, kxbVar, map);
    }

    @Override // c16
    public final aea d() {
        return descriptor;
    }
}
