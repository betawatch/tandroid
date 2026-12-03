// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z0b {
    public og7 a;
    public rtb b;
    public int c;
    public int d;
    public float e;

    public final void a(og7 og7Var) {
        this.a = og7Var;
        if (og7Var == null) {
            this.c = wtb.v0(wtb.A8, this.b);
            this.d = wtb.v0(wtb.s8, this.b);
            this.c = lo2.f(this.e, this.c, 603979776);
            this.d = lo2.f(this.e, this.d, -1);
            return;
        }
        int c = og7Var.c(wtb.I.o());
        int d = og7Var.d(wtb.I.o());
        rtb rtbVar = this.b;
        int f = lo2.f(0.75f, d, c);
        int v0 = ol.B(f) > 0.721f ? wtb.v0(wtb.v6, rtbVar) : wtb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = ol.B(v0) > 0.721f ? -16777216 : -1;
        this.c = lo2.f(this.e, this.c, 603979776);
        this.d = lo2.f(this.e, this.d, -1);
    }
}
