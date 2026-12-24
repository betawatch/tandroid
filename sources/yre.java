// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class yre {
    public static yz2 a(yz2 yz2Var, zz2 zz2Var) {
        zz2Var.getClass();
        if (ry5.a(yz2Var.getKey(), zz2Var)) {
            return yz2Var;
        }
        return null;
    }

    public static a03 b(yz2 yz2Var, zz2 zz2Var) {
        zz2Var.getClass();
        return ry5.a(yz2Var.getKey(), zz2Var) ? t54.a : yz2Var;
    }

    public static a03 c(yz2 yz2Var, a03 a03Var) {
        a03Var.getClass();
        return a03Var == t54.a ? yz2Var : (a03) a03Var.fold(yz2Var, new hp2((byte) 1));
    }
}
