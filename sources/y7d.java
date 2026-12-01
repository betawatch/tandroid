// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class y7d extends x7d {
    public lt5 o;
    public lt5 p;
    public lt5 q;

    public y7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // b8d
    public lt5 h() {
        lt5 lt5Var = this.p;
        if (lt5Var != null) {
            return lt5Var;
        }
        lt5 c = lt5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // b8d
    public lt5 j() {
        lt5 lt5Var = this.o;
        if (lt5Var != null) {
            return lt5Var;
        }
        lt5 c = lt5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // b8d
    public lt5 l() {
        lt5 lt5Var = this.q;
        if (lt5Var != null) {
            return lt5Var;
        }
        lt5 c = lt5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // v7d, b8d
    public e8d m(int i, int i2, int i3, int i4) {
        return e8d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // w7d, b8d
    public void s(lt5 lt5Var) {
    }
}
