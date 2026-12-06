// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wt2 extends vt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final xt2 u(ju2 ju2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        xt2 xt2Var = new xt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ju2Var, xt2Var);
        return xt2Var;
    }

    public final void v(double d) {
        if (d >= 0.0d) {
            this.g = d;
        } else {
            throw new IllegalArgumentException("precision " + d);
        }
    }

    public final void w() {
        this.e = 0.0d;
        this.f = Double.MAX_VALUE;
    }
}
