// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wa1 extends b4 {
    public final /* synthetic */ xa1 n;

    public wa1(xa1 xa1Var) {
        this.n = xa1Var;
    }

    @Override // b4
    public final String i() {
        va1 va1Var = (va1) this.n.a.get();
        if (va1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + va1Var.a + "]";
    }
}
