// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wci {
    public static final Object a(long j, vu4 vu4Var, hx2 hx2Var) {
        Object fq2Var;
        Object C;
        if (j <= 0) {
            throw new qze("Timed out immediately", null);
        }
        rze rzeVar = new rze(j, hx2Var);
        s1i.c(rzeVar, true, new fr3(cth.b(rzeVar.e.getContext()).a(rzeVar.f, rzeVar, rzeVar.d)));
        try {
            pef.a(2, vu4Var);
            fq2Var = vu4Var.invoke(rzeVar, rzeVar);
        } catch (Throwable th) {
            fq2Var = new fq2(th, false);
        }
        Object obj = dy2.a;
        if (fq2Var == obj || (C = rzeVar.C(fq2Var)) == hog.b) {
            return obj;
        }
        if (C instanceof fq2) {
            Throwable th2 = ((fq2) C).a;
            if (!(th2 instanceof qze)) {
                throw th2;
            }
            if (((qze) th2).a != rzeVar) {
                throw th2;
            }
            if (fq2Var instanceof fq2) {
                throw ((fq2) fq2Var).a;
            }
        } else {
            fq2Var = hog.a(C);
        }
        return fq2Var;
    }
}
