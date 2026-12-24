// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class zef {
    public static final Object a(long j, ow4 ow4Var, nz2 nz2Var) {
        Object hs2Var;
        Object C;
        if (j <= 0) {
            throw new o5c("Timed out immediately", null);
        }
        p5c p5cVar = new p5c(j, nz2Var);
        y4f.c(p5cVar, true, new is3(pwe.b(p5cVar.e.getContext()).a(p5cVar.f, p5cVar, p5cVar.d)));
        try {
            nkc.a(2, ow4Var);
            hs2Var = ow4Var.invoke(p5cVar, p5cVar);
        } catch (Throwable th) {
            hs2Var = new hs2(th, false);
        }
        Object obj = j03.a;
        if (hs2Var == obj || (C = p5cVar.C(hs2Var)) == ltd.b) {
            return obj;
        }
        if (C instanceof hs2) {
            Throwable th2 = ((hs2) C).a;
            if (!(th2 instanceof o5c)) {
                throw th2;
            }
            if (((o5c) th2).a != p5cVar) {
                throw th2;
            }
            if (hs2Var instanceof hs2) {
                throw ((hs2) hs2Var).a;
            }
        } else {
            hs2Var = ltd.a(C);
        }
        return hs2Var;
    }
}
