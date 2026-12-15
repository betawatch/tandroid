// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum z5c extends t6c {
    public z5c() {
        super("DoctypeName", 52);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        t3c t3cVar = d4cVar.m;
        if (ul1Var.o()) {
            t3cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d == 0) {
            d4cVar.m(this);
            t3cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            o4c o4cVar = t6c.a;
            if (d == '>') {
                d4cVar.j();
                d4cVar.c = o4cVar;
                return;
            } else if (d == 65535) {
                d4cVar.l(this);
                d4cVar.j();
                d4cVar.c = o4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                t3cVar.e.append(d);
                return;
            }
        }
        d4cVar.c = t6c.r0;
    }
}
