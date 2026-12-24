// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vw2 extends uw2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final ww2 u(ix2 ix2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        ww2 ww2Var = new ww2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ix2Var, ww2Var);
        return ww2Var;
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
