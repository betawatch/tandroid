// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class xme {
    public static rz2 a(rz2 rz2Var, sz2 sz2Var) {
        sz2Var.getClass();
        if (hx5.a(rz2Var.getKey(), sz2Var)) {
            return rz2Var;
        }
        return null;
    }

    public static tz2 b(rz2 rz2Var, sz2 sz2Var) {
        sz2Var.getClass();
        return hx5.a(rz2Var.getKey(), sz2Var) ? g54.a : rz2Var;
    }

    public static tz2 c(rz2 rz2Var, tz2 tz2Var) {
        tz2Var.getClass();
        return tz2Var == g54.a ? rz2Var : (tz2) tz2Var.fold(rz2Var, new xo2((byte) 1));
    }
}
