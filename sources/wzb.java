// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum wzb extends v1c {
    public wzb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            fzbVar.e();
            fzbVar.h.append(wk1Var.i());
            fzbVar.h("<" + wk1Var.i());
            fzbVar.a(v1c.R);
            return;
        }
        if (wk1Var.m('/')) {
            fzbVar.e();
            fzbVar.a(v1c.P);
        } else {
            fzbVar.f('<');
            fzbVar.c = v1c.L;
        }
    }
}
