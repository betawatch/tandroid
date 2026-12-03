// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z8d extends y8d {
    public static final d9d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = d9d.h(null, windowInsets);
    }

    public z8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override // y8d, u8d, a9d
    public eu5 f(int i) {
        return eu5.c(this.c.getInsets(c9d.a(i)));
    }

    @Override // y8d, u8d, a9d
    public eu5 g(int i) {
        return eu5.c(this.c.getInsetsIgnoringVisibility(c9d.a(i)));
    }

    @Override // y8d, u8d, a9d
    public boolean p(int i) {
        return this.c.isVisible(c9d.a(i));
    }
}
