// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
