// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class zoe {
    public static b03 a(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        if (ey5.a(b03Var.getKey(), c03Var)) {
            return b03Var;
        }
        return null;
    }

    public static d03 b(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        return ey5.a(b03Var.getKey(), c03Var) ? v54.a : b03Var;
    }

    public static d03 c(b03 b03Var, d03 d03Var) {
        d03Var.getClass();
        return d03Var == v54.a ? b03Var : (d03) d03Var.fold(b03Var, new jp2((byte) 1));
    }
}
