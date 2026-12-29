// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zt2 extends yt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final au2 u(cl2 cl2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        au2 au2Var = new au2(s(), this.d, this.e, this.f, this.g, this.a);
        q(cl2Var, au2Var);
        return au2Var;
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
