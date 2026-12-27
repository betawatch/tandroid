// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class z7f extends y7f {
    public r26 n;

    public z7f(h8f h8fVar, WindowInsets windowInsets) {
        super(h8fVar, windowInsets);
        this.n = null;
    }

    @Override // e8f
    public h8f b() {
        return h8f.h(null, this.c.consumeStableInsets());
    }

    @Override // e8f
    public h8f c() {
        return h8f.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // e8f
    public final r26 i() {
        r26 r26Var = this.n;
        if (r26Var != null) {
            return r26Var;
        }
        WindowInsets windowInsets = this.c;
        r26 b = r26.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // e8f
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // e8f
    public void s(r26 r26Var) {
        this.n = r26Var;
    }
}
