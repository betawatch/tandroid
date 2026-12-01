// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class v7f {
    public static final Object a(cz9 cz9Var, cz9 cz9Var2, hu4 hu4Var) {
        Object br2Var;
        Object C;
        try {
            ucc.a(2, hu4Var);
            br2Var = hu4Var.invoke(cz9Var2, cz9Var);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        zy2 zy2Var = zy2.a;
        if (br2Var == zy2Var || (C = cz9Var.C(br2Var)) == vkd.b) {
            return zy2Var;
        }
        if (C instanceof br2) {
            throw ((br2) C).a;
        }
        return vkd.a(C);
    }
}
