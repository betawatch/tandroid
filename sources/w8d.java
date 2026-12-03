// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class w8d extends v8d {
    public fu5 n;

    public w8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
        this.n = null;
    }

    @Override // b9d
    public e9d b() {
        return e9d.h(null, this.c.consumeStableInsets());
    }

    @Override // b9d
    public e9d c() {
        return e9d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // b9d
    public final fu5 i() {
        fu5 fu5Var = this.n;
        if (fu5Var != null) {
            return fu5Var;
        }
        WindowInsets windowInsets = this.c;
        fu5 b = fu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // b9d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // b9d
    public void s(fu5 fu5Var) {
        this.n = fu5Var;
    }
}
