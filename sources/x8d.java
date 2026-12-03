// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class x8d extends w8d {
    public eu5 o;
    public eu5 p;
    public eu5 q;

    public x8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // a9d
    public eu5 h() {
        eu5 eu5Var = this.p;
        if (eu5Var != null) {
            return eu5Var;
        }
        eu5 c = eu5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // a9d
    public eu5 j() {
        eu5 eu5Var = this.o;
        if (eu5Var != null) {
            return eu5Var;
        }
        eu5 c = eu5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // a9d
    public eu5 l() {
        eu5 eu5Var = this.q;
        if (eu5Var != null) {
            return eu5Var;
        }
        eu5 c = eu5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // u8d, a9d
    public d9d m(int i, int i2, int i3, int i4) {
        return d9d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // v8d, a9d
    public void s(eu5 eu5Var) {
    }
}
