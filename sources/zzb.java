// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum zzb extends x1c {
    public zzb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (!wk1Var.o()) {
            hzbVar.h("</");
            hzbVar.c = x1c.L;
            return;
        }
        hzbVar.d(false);
        czb czbVar = hzbVar.i;
        char i = wk1Var.i();
        czbVar.getClass();
        czbVar.y(String.valueOf(i));
        hzbVar.h.append(wk1Var.i());
        hzbVar.a(x1c.Q);
    }
}
