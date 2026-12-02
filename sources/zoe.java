// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
