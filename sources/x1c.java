// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum x1c extends q2c {
    public x1c() {
        super("AfterDoctypeName", 53);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        boolean j = kl1Var.j();
        l0c l0cVar = q2c.a;
        if (j) {
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
            return;
        }
        if (kl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            kl1Var.a();
            return;
        }
        if (kl1Var.m('>')) {
            a0cVar.j();
            a0cVar.a(l0cVar);
        } else if (kl1Var.l("PUBLIC")) {
            a0cVar.c = q2c.s0;
        } else if (kl1Var.l("SYSTEM")) {
            a0cVar.c = q2c.y0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.D0);
        }
    }
}
