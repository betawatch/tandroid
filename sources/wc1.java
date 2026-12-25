// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wc1 extends b4 {
    public final /* synthetic */ xc1 n;

    public wc1(xc1 xc1Var) {
        this.n = xc1Var;
    }

    @Override // b4
    public final String i() {
        vc1 vc1Var = (vc1) this.n.a.get();
        if (vc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + vc1Var.a + "]";
    }
}
