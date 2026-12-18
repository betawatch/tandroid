// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zb1 extends b4 {
    public final /* synthetic */ ac1 n;

    public zb1(ac1 ac1Var) {
        this.n = ac1Var;
    }

    @Override // b4
    public final String i() {
        yb1 yb1Var = (yb1) this.n.a.get();
        if (yb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + yb1Var.a + "]";
    }
}
