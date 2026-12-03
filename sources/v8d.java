// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class v8d extends u8d {
    public eu5 n;

    public v8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
        this.n = null;
    }

    @Override // a9d
    public d9d b() {
        return d9d.h(null, this.c.consumeStableInsets());
    }

    @Override // a9d
    public d9d c() {
        return d9d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // a9d
    public final eu5 i() {
        eu5 eu5Var = this.n;
        if (eu5Var != null) {
            return eu5Var;
        }
        WindowInsets windowInsets = this.c;
        eu5 b = eu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // a9d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // a9d
    public void s(eu5 eu5Var) {
        this.n = eu5Var;
    }
}
