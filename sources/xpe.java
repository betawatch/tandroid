// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class xpe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof p33) {
            return new p33(i1Var, str);
        }
        if (exc instanceof my4) {
            return new my4(i1Var, str);
        }
        throw new eu4();
    }
}
