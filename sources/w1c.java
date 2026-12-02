// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
