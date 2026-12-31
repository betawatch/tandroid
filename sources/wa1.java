// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wa1 extends d4 {
    public final /* synthetic */ xa1 n;

    public wa1(xa1 xa1Var) {
        this.n = xa1Var;
    }

    @Override // d4
    public final String i() {
        va1 va1Var = (va1) this.n.a.get();
        if (va1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + va1Var.a + "]";
    }
}
