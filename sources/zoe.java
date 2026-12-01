// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class zoe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof w23) {
            return new w23(i1Var, str);
        }
        if (exc instanceof sx4) {
            return new sx4(i1Var, str);
        }
        throw new lt4();
    }
}
