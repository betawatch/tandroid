// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class web {
    public fq7 a;
    public h8c b;
    public int c;
    public int d;
    public float e;

    public final void a(fq7 fq7Var) {
        this.a = fq7Var;
        if (fq7Var == null) {
            this.c = l8c.u0(l8c.u8, this.b);
            this.d = l8c.u0(l8c.m8, this.b);
            this.c = or2.f(this.e, this.c, 603979776);
            this.d = or2.f(this.e, this.d, -1);
            return;
        }
        int c = fq7Var.c(l8c.I.o());
        int d = fq7Var.d(l8c.I.o());
        h8c h8cVar = this.b;
        int f = or2.f(0.75f, d, c);
        int u0 = cn.B(f) > 0.721f ? l8c.u0(l8c.p6, h8cVar) : l8c.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = cn.B(u0) > 0.721f ? -16777216 : -1;
        this.c = or2.f(this.e, this.c, 603979776);
        this.d = or2.f(this.e, this.d, -1);
    }
}
