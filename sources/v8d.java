// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class v8d extends u8d {
    public gu5 n;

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
    public final gu5 i() {
        gu5 gu5Var = this.n;
        if (gu5Var != null) {
            return gu5Var;
        }
        WindowInsets windowInsets = this.c;
        gu5 b = gu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // a9d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // a9d
    public void s(gu5 gu5Var) {
        this.n = gu5Var;
    }
}
