// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class wdh {
    public static fz2 a(fz2 fz2Var, gz2 gz2Var) {
        gz2Var.getClass();
        if (uy5.a(fz2Var.getKey(), gz2Var)) {
            return fz2Var;
        }
        return null;
    }

    public static hz2 b(fz2 fz2Var, gz2 gz2Var) {
        gz2Var.getClass();
        return uy5.a(fz2Var.getKey(), gz2Var) ? z54.a : fz2Var;
    }

    public static hz2 c(fz2 fz2Var, hz2 hz2Var) {
        hz2Var.getClass();
        return hz2Var == z54.a ? fz2Var : (hz2) hz2Var.fold(fz2Var, new to2((byte) 1));
    }
}
