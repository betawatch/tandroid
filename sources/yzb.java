// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum yzb extends x1c {
    public yzb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            hzbVar.e();
            hzbVar.h.append(wk1Var.i());
            hzbVar.h("<" + wk1Var.i());
            hzbVar.a(x1c.R);
            return;
        }
        if (wk1Var.m('/')) {
            hzbVar.e();
            hzbVar.a(x1c.P);
        } else {
            hzbVar.f('<');
            hzbVar.c = x1c.L;
        }
    }
}
