// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
