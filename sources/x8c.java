// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum x8c extends t9c {
    public x8c() {
        super("Doctype", 50);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        y8c y8cVar = t9c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            d7cVar.c = y8cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                d7cVar.m(this);
                d7cVar.c = y8cVar;
                return;
            }
            d7cVar.l(this);
        }
        d7cVar.m(this);
        d7cVar.m.s();
        d7cVar.j();
        d7cVar.c = t9c.a;
    }
}
