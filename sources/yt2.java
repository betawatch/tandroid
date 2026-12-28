// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class yt2 extends xt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final zt2 u(bl2 bl2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        zt2 zt2Var = new zt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(bl2Var, zt2Var);
        return zt2Var;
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
