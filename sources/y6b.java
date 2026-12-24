// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y6b {
    public fk7 a;
    public k0c b;
    public int c;
    public int d;
    public float e;

    public final void a(fk7 fk7Var) {
        this.a = fk7Var;
        if (fk7Var == null) {
            this.c = p0c.u0(p0c.u8, this.b);
            this.d = p0c.u0(p0c.m8, this.b);
            this.c = fp2.f(this.e, this.c, 603979776);
            this.d = fp2.f(this.e, this.d, -1);
            return;
        }
        int c = fk7Var.c(p0c.I.o());
        int d = fk7Var.d(p0c.I.o());
        k0c k0cVar = this.b;
        int f = fp2.f(0.75f, d, c);
        int u0 = bm.B(f) > 0.721f ? p0c.u0(p0c.p6, k0cVar) : p0c.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = bm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = fp2.f(this.e, this.c, 603979776);
        this.d = fp2.f(this.e, this.d, -1);
    }
}
