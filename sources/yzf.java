// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class yzf extends xzf {
    public dx5 n;

    public yzf(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
        this.n = null;
    }

    @Override // d0g
    public g0g b() {
        return g0g.h(null, this.c.consumeStableInsets());
    }

    @Override // d0g
    public g0g c() {
        return g0g.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // d0g
    public final dx5 i() {
        dx5 dx5Var = this.n;
        if (dx5Var != null) {
            return dx5Var;
        }
        WindowInsets windowInsets = this.c;
        dx5 b = dx5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // d0g
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // d0g
    public void s(dx5 dx5Var) {
        this.n = dx5Var;
    }
}
