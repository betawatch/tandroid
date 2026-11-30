// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w91 extends b4 {
    public final /* synthetic */ x91 n;

    public w91(x91 x91Var) {
        this.n = x91Var;
    }

    @Override // b4
    public final String i() {
        v91 v91Var = (v91) this.n.a.get();
        if (v91Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + v91Var.a + "]";
    }
}
