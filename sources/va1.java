// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class va1 extends b4 {
    public final /* synthetic */ wa1 n;

    public va1(wa1 wa1Var) {
        this.n = wa1Var;
    }

    @Override // b4
    public final String i() {
        ua1 ua1Var = (ua1) this.n.a.get();
        if (ua1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ua1Var.a + "]";
    }
}
