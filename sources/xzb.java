// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum xzb extends x1c {
    public xzb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
            return;
        }
        char d = wk1Var.d();
        vzb vzbVar = x1c.L;
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.f((char) 65533);
            hzbVar.c = vzbVar;
        } else {
            if (d == '-') {
                hzbVar.f(d);
                return;
            }
            if (d == '<') {
                hzbVar.c = x1c.O;
            } else if (d != '>') {
                hzbVar.f(d);
                hzbVar.c = vzbVar;
            } else {
                hzbVar.f(d);
                hzbVar.c = x1c.f;
            }
        }
    }
}
