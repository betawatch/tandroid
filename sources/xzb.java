// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum xzb extends v1c {
    public xzb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (!wk1Var.o()) {
            fzbVar.h("</");
            fzbVar.c = v1c.L;
            return;
        }
        fzbVar.d(false);
        azb azbVar = fzbVar.i;
        char i = wk1Var.i();
        azbVar.getClass();
        azbVar.y(String.valueOf(i));
        fzbVar.h.append(wk1Var.i());
        fzbVar.a(v1c.Q);
    }
}
