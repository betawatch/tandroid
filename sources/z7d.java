// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class z7d extends y7d {
    public kt5 o;
    public kt5 p;
    public kt5 q;

    public z7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // c8d
    public kt5 h() {
        kt5 kt5Var = this.p;
        if (kt5Var != null) {
            return kt5Var;
        }
        kt5 c = kt5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // c8d
    public kt5 j() {
        kt5 kt5Var = this.o;
        if (kt5Var != null) {
            return kt5Var;
        }
        kt5 c = kt5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // c8d
    public kt5 l() {
        kt5 kt5Var = this.q;
        if (kt5Var != null) {
            return kt5Var;
        }
        kt5 c = kt5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // w7d, c8d
    public f8d m(int i, int i2, int i3, int i4) {
        return f8d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // x7d, c8d
    public void s(kt5 kt5Var) {
    }
}
