// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum y1c extends q2c {
    public y1c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            a0cVar.c = q2c.t0;
            return;
        }
        if (d == '\"') {
            a0cVar.m(this);
            a0cVar.c = q2c.u0;
            return;
        }
        if (d == '\'') {
            a0cVar.m(this);
            a0cVar.c = q2c.v0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.m(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else if (d != 65535) {
            a0cVar.m(this);
            a0cVar.c = q2c.D0;
        } else {
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
