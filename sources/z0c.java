// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum z0c extends v1c {
    public z0c() {
        super("Doctype", 50);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        a1c a1cVar = v1c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            fzbVar.c = a1cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                fzbVar.m(this);
                fzbVar.c = a1cVar;
                return;
            }
            fzbVar.l(this);
        }
        fzbVar.m(this);
        fzbVar.m.s();
        fzbVar.j();
        fzbVar.c = v1c.a;
    }
}
