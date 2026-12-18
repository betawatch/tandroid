// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zcb {
    public uo7 a;
    public f6c b;
    public int c;
    public int d;
    public float e;

    public final void a(uo7 uo7Var) {
        this.a = uo7Var;
        if (uo7Var == null) {
            this.c = j6c.u0(j6c.u8, this.b);
            this.d = j6c.u0(j6c.m8, this.b);
            this.c = lq2.f(this.e, this.c, 603979776);
            this.d = lq2.f(this.e, this.d, -1);
            return;
        }
        int c = uo7Var.c(j6c.I.o());
        int d = uo7Var.d(j6c.I.o());
        f6c f6cVar = this.b;
        int f = lq2.f(0.75f, d, c);
        int u0 = cm.B(f) > 0.721f ? j6c.u0(j6c.p6, f6cVar) : j6c.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = cm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = lq2.f(this.e, this.c, 603979776);
        this.d = lq2.f(this.e, this.d, -1);
    }
}
