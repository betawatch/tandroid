// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum y0c extends q2c {
    public y0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        v0c v0cVar = q2c.S;
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.f((char) 65533);
            a0cVar.c = v0cVar;
            return;
        }
        if (d == '-') {
            a0cVar.f(d);
            return;
        }
        if (d == '<') {
            a0cVar.f(d);
            a0cVar.c = q2c.V;
        } else if (d == '>') {
            a0cVar.f(d);
            a0cVar.c = q2c.f;
        } else if (d != 65535) {
            a0cVar.f(d);
            a0cVar.c = v0cVar;
        } else {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
        }
    }
}
