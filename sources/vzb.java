// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum vzb extends x1c {
    public vzb() {
        super("ScriptDataEscaped", 21);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
            return;
        }
        char i = wk1Var.i();
        if (i == 0) {
            hzbVar.m(this);
            wk1Var.a();
            hzbVar.f((char) 65533);
        } else if (i == '-') {
            hzbVar.f('-');
            hzbVar.a(x1c.M);
        } else if (i != '<') {
            hzbVar.h(wk1Var.g('-', '<', 0));
        } else {
            hzbVar.a(x1c.O);
        }
    }
}
