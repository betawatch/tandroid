// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class v8h {
    public static final Object a(gba gbaVar, gba gbaVar2, j15 j15Var) {
        Object iu2Var;
        Object C;
        try {
            oae.a(2, j15Var);
            iu2Var = j15Var.invoke(gbaVar2, gbaVar);
        } catch (Throwable th) {
            iu2Var = new iu2(th, false);
        }
        k23 k23Var = k23.a;
        if (iu2Var == k23Var || (C = gbaVar.C(iu2Var)) == blf.b) {
            return k23Var;
        }
        if (C instanceof iu2) {
            throw ((iu2) C).a;
        }
        return blf.a(C);
    }
}
