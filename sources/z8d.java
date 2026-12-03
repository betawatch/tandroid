// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
    public gu5 f(int i) {
        return gu5.c(this.c.getInsets(c9d.a(i)));
    }

    @Override // y8d, u8d, a9d
    public gu5 g(int i) {
        return gu5.c(this.c.getInsetsIgnoringVisibility(c9d.a(i)));
    }

    @Override // y8d, u8d, a9d
    public boolean p(int i) {
        return this.c.isVisible(c9d.a(i));
    }
}
