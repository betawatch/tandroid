// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class w7d extends v7d {
    public lt5 n;

    public w7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
        this.n = null;
    }

    @Override // b8d
    public e8d b() {
        return e8d.h(null, this.c.consumeStableInsets());
    }

    @Override // b8d
    public e8d c() {
        return e8d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // b8d
    public final lt5 i() {
        lt5 lt5Var = this.n;
        if (lt5Var != null) {
            return lt5Var;
        }
        WindowInsets windowInsets = this.c;
        lt5 b = lt5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // b8d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // b8d
    public void s(lt5 lt5Var) {
        this.n = lt5Var;
    }
}
