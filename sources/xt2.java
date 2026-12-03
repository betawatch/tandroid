// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xt2 extends qt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final yt2 v(eu2 eu2Var) {
        IntSupplier xv9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            xv9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            xv9Var = new xv9(this.d);
        }
        yt2 yt2Var = new yt2(s(), xv9Var, this.f, this.g, this.h, this.a);
        q(eu2Var, yt2Var);
        return yt2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            nf6.i(z00.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
