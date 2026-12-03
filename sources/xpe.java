// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class xpe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof q33) {
            return new q33(i1Var, str);
        }
        if (exc instanceof oy4) {
            return new oy4(i1Var, str);
        }
        throw new gu4();
    }
}
