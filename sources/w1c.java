// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum w1c extends q2c {
    public w1c() {
        super("DoctypeName", 52);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        if (kl1Var.o()) {
            qzbVar.e.append(kl1Var.e());
            return;
        }
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            qzbVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            l0c l0cVar = q2c.a;
            if (d == '>') {
                a0cVar.j();
                a0cVar.c = l0cVar;
                return;
            } else if (d == 65535) {
                a0cVar.l(this);
                a0cVar.j();
                a0cVar.c = l0cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                qzbVar.e.append(d);
                return;
            }
        }
        a0cVar.c = q2c.r0;
    }
}
