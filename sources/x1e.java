// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class x1e {
    public static tx2 a(tx2 tx2Var, ux2 ux2Var) {
        ux2Var.getClass();
        if (us5.a(tx2Var.getKey(), ux2Var)) {
            return tx2Var;
        }
        return null;
    }

    public static vx2 b(tx2 tx2Var, ux2 ux2Var) {
        ux2Var.getClass();
        return us5.a(tx2Var.getKey(), ux2Var) ? d34.a : tx2Var;
    }

    public static vx2 c(tx2 tx2Var, vx2 vx2Var) {
        vx2Var.getClass();
        return vx2Var == d34.a ? tx2Var : (vx2) vx2Var.fold(tx2Var, new gn2((byte) 1));
    }
}
