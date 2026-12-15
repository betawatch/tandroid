// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class wcd extends vcd {
    public sw5 n;

    public wcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
        this.n = null;
    }

    @Override // bdd
    public edd b() {
        return edd.h(null, this.c.consumeStableInsets());
    }

    @Override // bdd
    public edd c() {
        return edd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // bdd
    public final sw5 i() {
        sw5 sw5Var = this.n;
        if (sw5Var != null) {
            return sw5Var;
        }
        WindowInsets windowInsets = this.c;
        sw5 b = sw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // bdd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // bdd
    public void s(sw5 sw5Var) {
        this.n = sw5Var;
    }
}
