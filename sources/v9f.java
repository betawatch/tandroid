// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class v9f {
    public static final Object a(long j, tv4 tv4Var, gz2 gz2Var) {
        Object yr2Var;
        Object C;
        if (j <= 0) {
            throw new a1c("Timed out immediately", null);
        }
        b1c b1cVar = new b1c(j, gz2Var);
        wze.c(b1cVar, true, new pr3(mre.b(b1cVar.e.getContext()).a(b1cVar.f, b1cVar, b1cVar.d)));
        try {
            hgc.a(2, tv4Var);
            yr2Var = tv4Var.invoke(b1cVar, b1cVar);
        } catch (Throwable th) {
            yr2Var = new yr2(th, false);
        }
        Object obj = c03.a;
        if (yr2Var == obj || (C = b1cVar.C(yr2Var)) == jod.b) {
            return obj;
        }
        if (C instanceof yr2) {
            Throwable th2 = ((yr2) C).a;
            if (!(th2 instanceof a1c)) {
                throw th2;
            }
            if (((a1c) th2).a != b1cVar) {
                throw th2;
            }
            if (yr2Var instanceof yr2) {
                throw ((yr2) yr2Var).a;
            }
        } else {
            yr2Var = jod.a(C);
        }
        return yr2Var;
    }
}
