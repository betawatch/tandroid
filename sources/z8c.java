// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum z8c extends t9c {
    public z8c() {
        super("DoctypeName", 52);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        if (rl1Var.o()) {
            u6cVar.e.append(rl1Var.e());
            return;
        }
        char d = rl1Var.d();
        if (d == 0) {
            d7cVar.m(this);
            u6cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            o7c o7cVar = t9c.a;
            if (d == '>') {
                d7cVar.j();
                d7cVar.c = o7cVar;
                return;
            } else if (d == 65535) {
                d7cVar.l(this);
                d7cVar.j();
                d7cVar.c = o7cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                u6cVar.e.append(d);
                return;
            }
        }
        d7cVar.c = t9c.r0;
    }
}
