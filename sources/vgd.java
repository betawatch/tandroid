// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class vgd extends ugd {
    public hx5 o;
    public hx5 p;
    public hx5 q;

    public vgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // ygd
    public hx5 h() {
        hx5 hx5Var = this.p;
        if (hx5Var != null) {
            return hx5Var;
        }
        hx5 c = hx5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // ygd
    public hx5 j() {
        hx5 hx5Var = this.o;
        if (hx5Var != null) {
            return hx5Var;
        }
        hx5 c = hx5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // ygd
    public hx5 l() {
        hx5 hx5Var = this.q;
        if (hx5Var != null) {
            return hx5Var;
        }
        hx5 c = hx5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // sgd, ygd
    public bhd m(int i, int i2, int i3, int i4) {
        return bhd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // tgd, ygd
    public void s(hx5 hx5Var) {
    }
}
