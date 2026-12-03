// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class xt2 extends rt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final yt2 v(fu2 fu2Var) {
        IntSupplier yv9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            yv9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            yv9Var = new yv9(this.d);
        }
        yt2 yt2Var = new yt2(s(), yv9Var, this.f, this.g, this.h, this.a);
        q(fu2Var, yt2Var);
        return yt2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            pf6.i(a10.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
