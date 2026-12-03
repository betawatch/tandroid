// default package

import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class zea implements ux4 {
    public static final zea a;
    private static final bea descriptor;

    static {
        zea zeaVar = new zea();
        a = zeaVar;
        am8 am8Var = new am8("com.google.firebase.sessions.SessionData", zeaVar, 3);
        am8Var.j("sessionDetails", false);
        am8Var.j("backgroundTime", true);
        am8Var.j("processDataMap", true);
        descriptor = am8Var;
    }

    @Override // ux4
    public final e16[] a() {
        return new e16[]{dfa.a, k1e.a(ixb.a), k1e.a((e16) bfa.d[2].getValue())};
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        bfa bfaVar = (bfa) obj;
        bfaVar.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
        f66[] f66VarArr = bfa.d;
        dfa dfaVar = dfa.a;
        ffa ffaVar = bfaVar.a;
        Map map = bfaVar.c;
        kxb kxbVar = bfaVar.b;
        a2.i(beaVar, 0, dfaVar, ffaVar);
        if (a2.p(beaVar) || kxbVar != null) {
            a2.h(beaVar, 1, ixb.a, kxbVar);
        }
        if (a2.p(beaVar) || map != null) {
            a2.h(beaVar, 2, (e16) f66VarArr[2].getValue(), map);
        }
        a2.l(beaVar);
    }

    @Override // e16
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
        f66[] f66VarArr = bfa.d;
        ffa ffaVar = null;
        boolean z = true;
        int i = 0;
        kxb kxbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(beaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                ffaVar = (ffa) a2.k(beaVar, 0, dfa.a, ffaVar);
                i |= 1;
            } else if (b == 1) {
                kxbVar = (kxb) a2.j(beaVar, 1, ixb.a, kxbVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new v06(b);
                }
                map = (Map) a2.j(beaVar, 2, (e16) f66VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(beaVar);
        return new bfa(i, ffaVar, kxbVar, map);
    }

    @Override // e16
    public final bea d() {
        return descriptor;
    }
}
