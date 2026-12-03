// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum x1c extends q2c {
    public x1c() {
        super("AfterDoctypeName", 53);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        l0c l0cVar = q2c.a;
        if (j) {
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
            return;
        }
        if (jl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            jl1Var.a();
            return;
        }
        if (jl1Var.m('>')) {
            a0cVar.j();
            a0cVar.a(l0cVar);
        } else if (jl1Var.l("PUBLIC")) {
            a0cVar.c = q2c.s0;
        } else if (jl1Var.l("SYSTEM")) {
            a0cVar.c = q2c.y0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.D0);
        }
    }
}
