// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class x7d extends w7d {
    public kt5 n;

    public x7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
        this.n = null;
    }

    @Override // c8d
    public f8d b() {
        return f8d.h(null, this.c.consumeStableInsets());
    }

    @Override // c8d
    public f8d c() {
        return f8d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // c8d
    public final kt5 i() {
        kt5 kt5Var = this.n;
        if (kt5Var != null) {
            return kt5Var;
        }
        WindowInsets windowInsets = this.c;
        kt5 b = kt5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // c8d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // c8d
    public void s(kt5 kt5Var) {
        this.n = kt5Var;
    }
}
