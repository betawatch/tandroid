// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
