// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w2b {
    public gh7 a;
    public nvb b;
    public int c;
    public int d;
    public float e;

    public final void a(gh7 gh7Var) {
        this.a = gh7Var;
        if (gh7Var == null) {
            this.c = svb.w0(svb.A8, this.b);
            this.d = svb.w0(svb.s8, this.b);
            this.c = qo2.f(this.e, this.c, 603979776);
            this.d = qo2.f(this.e, this.d, -1);
            return;
        }
        int c = gh7Var.c(svb.I.o());
        int d = gh7Var.d(svb.I.o());
        nvb nvbVar = this.b;
        int f = qo2.f(0.75f, d, c);
        int w0 = ul.B(f) > 0.721f ? svb.w0(svb.v6, nvbVar) : svb.a(0.08f, -0.08f, f);
        this.c = w0;
        this.d = ul.B(w0) > 0.721f ? -16777216 : -1;
        this.c = qo2.f(this.e, this.c, 603979776);
        this.d = qo2.f(this.e, this.d, -1);
    }
}
