// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class w7f {
    public static final Object a(dz9 dz9Var, dz9 dz9Var2, gu4 gu4Var) {
        Object br2Var;
        Object C;
        try {
            wcc.a(2, gu4Var);
            br2Var = gu4Var.invoke(dz9Var2, dz9Var);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        zy2 zy2Var = zy2.a;
        if (br2Var == zy2Var || (C = dz9Var.C(br2Var)) == wkd.b) {
            return zy2Var;
        }
        if (C instanceof br2) {
            throw ((br2) C).a;
        }
        return wkd.a(C);
    }
}
