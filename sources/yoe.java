// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class yoe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof w23) {
            return new w23(i1Var, str);
        }
        if (exc instanceof tx4) {
            return new tx4(i1Var, str);
        }
        throw new mt4();
    }
}
