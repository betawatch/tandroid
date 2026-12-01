// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
