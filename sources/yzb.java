// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
