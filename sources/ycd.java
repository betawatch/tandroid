// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ycd extends xcd {
    public sw5 o;
    public sw5 p;
    public sw5 q;

    public ycd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // bdd
    public sw5 h() {
        sw5 sw5Var = this.p;
        if (sw5Var != null) {
            return sw5Var;
        }
        sw5 c = sw5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // bdd
    public sw5 j() {
        sw5 sw5Var = this.o;
        if (sw5Var != null) {
            return sw5Var;
        }
        sw5 c = sw5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // bdd
    public sw5 l() {
        sw5 sw5Var = this.q;
        if (sw5Var != null) {
            return sw5Var;
        }
        sw5 c = sw5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // vcd, bdd
    public edd m(int i, int i2, int i3, int i4) {
        return edd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // wcd, bdd
    public void s(sw5 sw5Var) {
    }
}
