// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
