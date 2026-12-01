// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum vzb extends v1c {
    public vzb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            fzbVar.l(this);
            fzbVar.c = v1c.a;
            return;
        }
        char d = wk1Var.d();
        tzb tzbVar = v1c.L;
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.f((char) 65533);
            fzbVar.c = tzbVar;
        } else {
            if (d == '-') {
                fzbVar.f(d);
                return;
            }
            if (d == '<') {
                fzbVar.c = v1c.O;
            } else if (d != '>') {
                fzbVar.f(d);
                fzbVar.c = tzbVar;
            } else {
                fzbVar.f(d);
                fzbVar.c = v1c.f;
            }
        }
    }
}
