// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vxa {
    public sd7 a;
    public kqb b;
    public int c;
    public int d;
    public float e;

    public final void a(sd7 sd7Var) {
        this.a = sd7Var;
        if (sd7Var == null) {
            this.c = pqb.v0(pqb.A8, this.b);
            this.d = pqb.v0(pqb.s8, this.b);
            this.c = en2.f(this.e, this.c, 603979776);
            this.d = en2.f(this.e, this.d, -1);
            return;
        }
        int c = sd7Var.c(pqb.I.o());
        int d = sd7Var.d(pqb.I.o());
        kqb kqbVar = this.b;
        int f = en2.f(0.75f, d, c);
        int v0 = gl.B(f) > 0.721f ? pqb.v0(pqb.v6, kqbVar) : pqb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = gl.B(v0) > 0.721f ? -16777216 : -1;
        this.c = en2.f(this.e, this.c, 603979776);
        this.d = en2.f(this.e, this.d, -1);
    }
}
