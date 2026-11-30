// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class x4f {
    public static final Object a(sw9 sw9Var, sw9 sw9Var2, ft4 ft4Var) {
        Object hq2Var;
        Object C;
        try {
            iac.a(2, ft4Var);
            hq2Var = ft4Var.invoke(sw9Var2, sw9Var);
        } catch (Throwable th) {
            hq2Var = new hq2(th, false);
        }
        ey2 ey2Var = ey2.a;
        if (hq2Var == ey2Var || (C = sw9Var.C(hq2Var)) == vhd.b) {
            return ey2Var;
        }
        if (C instanceof hq2) {
            throw ((hq2) C).a;
        }
        return vhd.a(C);
    }
}
