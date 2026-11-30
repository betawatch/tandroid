// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum wyb extends p0c {
    public wyb() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        uyb uybVar = p0c.S;
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.f((char) 65533);
            zxbVar.c = uybVar;
        } else if (d == '-') {
            zxbVar.f(d);
            zxbVar.c = p0c.U;
        } else if (d == '<') {
            zxbVar.f(d);
            zxbVar.c = p0c.V;
        } else if (d != 65535) {
            zxbVar.f(d);
            zxbVar.c = uybVar;
        } else {
            zxbVar.l(this);
            zxbVar.c = p0c.a;
        }
    }
}
