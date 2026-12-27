// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class y7h {
    public static final Object a(long j, j15 j15Var, o13 o13Var) {
        Object iu2Var;
        Object C;
        if (j <= 0) {
            throw new dvd("Timed out immediately", null);
        }
        evd evdVar = new evd(j, o13Var);
        pxg.c(evdVar, true, new uv3(qog.b(evdVar.e.getContext()).a(evdVar.f, evdVar, evdVar.d)));
        try {
            oae.a(2, j15Var);
            iu2Var = j15Var.invoke(evdVar, evdVar);
        } catch (Throwable th) {
            iu2Var = new iu2(th, false);
        }
        Object obj = k23.a;
        if (iu2Var == obj || (C = evdVar.C(iu2Var)) == blf.b) {
            return obj;
        }
        if (C instanceof iu2) {
            Throwable th2 = ((iu2) C).a;
            if (!(th2 instanceof dvd)) {
                throw th2;
            }
            if (((dvd) th2).a != evdVar) {
                throw th2;
            }
            if (iu2Var instanceof iu2) {
                throw ((iu2) iu2Var).a;
            }
        } else {
            iu2Var = blf.a(C);
        }
        return iu2Var;
    }
}
