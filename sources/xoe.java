// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class xoe {
    public static b03 a(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        if (dy5.a(b03Var.getKey(), c03Var)) {
            return b03Var;
        }
        return null;
    }

    public static d03 b(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        return dy5.a(b03Var.getKey(), c03Var) ? u54.a : b03Var;
    }

    public static d03 c(b03 b03Var, d03 d03Var) {
        d03Var.getClass();
        return d03Var == u54.a ? b03Var : (d03) d03Var.fold(b03Var, new jp2((byte) 1));
    }
}
