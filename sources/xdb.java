// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xdb {
    public sp7 a;
    public z6c b;
    public int c;
    public int d;
    public float e;

    public final void a(sp7 sp7Var) {
        this.a = sp7Var;
        if (sp7Var == null) {
            this.c = d7c.u0(d7c.u8, this.b);
            this.d = d7c.u0(d7c.m8, this.b);
            this.c = mr2.f(this.e, this.c, 603979776);
            this.d = mr2.f(this.e, this.d, -1);
            return;
        }
        int c = sp7Var.c(d7c.I.o());
        int d = sp7Var.d(d7c.I.o());
        z6c z6cVar = this.b;
        int f = mr2.f(0.75f, d, c);
        int u0 = cn.B(f) > 0.721f ? d7c.u0(d7c.p6, z6cVar) : d7c.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = cn.B(u0) > 0.721f ? -16777216 : -1;
        this.c = mr2.f(this.e, this.c, 603979776);
        this.d = mr2.f(this.e, this.d, -1);
    }
}
