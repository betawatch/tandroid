// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
