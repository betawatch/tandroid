// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
