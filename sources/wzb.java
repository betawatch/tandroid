// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum wzb extends p0c {
    public wzb() {
        super("AfterDoctypeName", 53);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        kyb kybVar = p0c.a;
        if (j) {
            zxbVar.l(this);
            zxbVar.j();
            zxbVar.c = kybVar;
            return;
        }
        if (kk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            kk1Var.a();
            return;
        }
        if (kk1Var.m('>')) {
            zxbVar.j();
            zxbVar.a(kybVar);
        } else if (kk1Var.l("PUBLIC")) {
            zxbVar.c = p0c.s0;
        } else if (kk1Var.l("SYSTEM")) {
            zxbVar.c = p0c.y0;
        } else {
            zxbVar.m(this);
            zxbVar.a(p0c.D0);
        }
    }
}
