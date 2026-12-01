// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum w1c extends x1c {
    public w1c() {
        super("EndTagOpen", 8);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        szb szbVar = x1c.a;
        if (j) {
            hzbVar.l(this);
            hzbVar.h("</");
            hzbVar.c = szbVar;
        } else if (wk1Var.o()) {
            hzbVar.d(false);
            hzbVar.c = x1c.r;
        } else if (wk1Var.m('>')) {
            hzbVar.m(this);
            hzbVar.a(szbVar);
        } else {
            hzbVar.m(this);
            hzbVar.a(x1c.g0);
        }
    }
}
