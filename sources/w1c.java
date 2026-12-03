// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum w1c extends q2c {
    public w1c() {
        super("DoctypeName", 52);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        if (jl1Var.o()) {
            rzbVar.e.append(jl1Var.e());
            return;
        }
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            rzbVar.e.append((char) 65533);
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
                rzbVar.e.append(d);
                return;
            }
        }
        a0cVar.c = q2c.r0;
    }
}
