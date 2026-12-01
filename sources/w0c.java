// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum w0c extends x1c {
    public w0c() {
        super("Comment", 46);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        xyb xybVar = hzbVar.n;
        char i = wk1Var.i();
        if (i == 0) {
            hzbVar.m(this);
            wk1Var.a();
            xybVar.e.append((char) 65533);
        } else if (i == '-') {
            hzbVar.a(x1c.l0);
        } else {
            if (i != 65535) {
                xybVar.e.append(wk1Var.g('-', 0));
                return;
            }
            hzbVar.l(this);
            hzbVar.i();
            hzbVar.c = x1c.a;
        }
    }
}
