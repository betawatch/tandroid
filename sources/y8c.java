// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum y8c extends t9c {
    public y8c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        boolean o = rl1Var.o();
        z8c z8cVar = t9c.q0;
        if (o) {
            u6cVar.s();
            d7cVar.c = z8cVar;
            return;
        }
        char d = rl1Var.d();
        if (d == 0) {
            d7cVar.m(this);
            u6cVar.s();
            u6cVar.e.append((char) 65533);
            d7cVar.c = z8cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                d7cVar.l(this);
                u6cVar.s();
                d7cVar.j();
                d7cVar.c = t9c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            u6cVar.s();
            u6cVar.e.append(d);
            d7cVar.c = z8cVar;
        }
    }
}
