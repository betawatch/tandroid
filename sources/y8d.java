// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class y8d extends x8d {
    public fu5 o;
    public fu5 p;
    public fu5 q;

    public y8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // b9d
    public fu5 h() {
        fu5 fu5Var = this.p;
        if (fu5Var != null) {
            return fu5Var;
        }
        fu5 c = fu5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // b9d
    public fu5 j() {
        fu5 fu5Var = this.o;
        if (fu5Var != null) {
            return fu5Var;
        }
        fu5 c = fu5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // b9d
    public fu5 l() {
        fu5 fu5Var = this.q;
        if (fu5Var != null) {
            return fu5Var;
        }
        fu5 c = fu5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // v8d, b9d
    public e9d m(int i, int i2, int i3, int i4) {
        return e9d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // w8d, b9d
    public void s(fu5 fu5Var) {
    }
}
