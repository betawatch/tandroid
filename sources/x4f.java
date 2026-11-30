// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class x4f {
    public static final Object a(long j, kt4 kt4Var, kx2 kx2Var) {
        Object iq2Var;
        Object C;
        if (j <= 0) {
            throw new jwb("Timed out immediately", null);
        }
        kwb kwbVar = new kwb(j, kx2Var);
        yue.c(kwbVar, true, new sp3(tme.b(kwbVar.e.getContext()).a(kwbVar.f, kwbVar, kwbVar.d)));
        try {
            pbc.a(2, kt4Var);
            iq2Var = kt4Var.invoke(kwbVar, kwbVar);
        } catch (Throwable th) {
            iq2Var = new iq2(th, false);
        }
        Object obj = gy2.a;
        if (iq2Var == obj || (C = kwbVar.C(iq2Var)) == sjd.b) {
            return obj;
        }
        if (C instanceof iq2) {
            Throwable th2 = ((iq2) C).a;
            if (!(th2 instanceof jwb)) {
                throw th2;
            }
            if (((jwb) th2).a != kwbVar) {
                throw th2;
            }
            if (iq2Var instanceof iq2) {
                throw ((iq2) iq2Var).a;
            }
        } else {
            iq2Var = sjd.a(C);
        }
        return iq2Var;
    }
}
