// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wkg {
    public static z13 a(z13 z13Var, a23 a23Var) {
        a23Var.getClass();
        if (g46.a(z13Var.getKey(), a23Var)) {
            return z13Var;
        }
        return null;
    }

    public static b23 b(z13 z13Var, a23 a23Var) {
        a23Var.getClass();
        return g46.a(z13Var.getKey(), a23Var) ? o94.a : z13Var;
    }

    public static b23 c(z13 z13Var, b23 b23Var) {
        b23Var.getClass();
        return b23Var == o94.a ? z13Var : (b23) b23Var.fold(z13Var, new hr2((byte) 1));
    }
}
