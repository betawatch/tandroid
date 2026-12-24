// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
