// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class vqf {
    public static final Object a(nca ncaVar, nca ncaVar2, q15 q15Var) {
        Object ru2Var;
        Object C;
        try {
            wsc.a(2, q15Var);
            ru2Var = q15Var.invoke(ncaVar2, ncaVar);
        } catch (Throwable th) {
            ru2Var = new ru2(th, false);
        }
        t23 t23Var = t23.a;
        if (ru2Var == t23Var || (C = ncaVar.C(ru2Var)) == e3e.b) {
            return t23Var;
        }
        if (C instanceof ru2) {
            throw ((ru2) C).a;
        }
        return e3e.a(C);
    }
}
