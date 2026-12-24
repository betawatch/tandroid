// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yc1 extends b4 {
    public final /* synthetic */ zc1 n;

    public yc1(zc1 zc1Var) {
        this.n = zc1Var;
    }

    @Override // b4
    public final String i() {
        xc1 xc1Var = (xc1) this.n.a.get();
        if (xc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + xc1Var.a + "]";
    }
}
