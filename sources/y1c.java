// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
