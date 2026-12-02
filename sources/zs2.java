// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class zs2 extends ys2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final at2 u(mt2 mt2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        at2 at2Var = new at2(s(), this.d, this.e, this.f, this.g, this.a);
        q(mt2Var, at2Var);
        return at2Var;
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
