// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w6d extends v6d {
    public static final a7d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = a7d.h(null, windowInsets);
    }

    public w6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
    }

    @Override // v6d, r6d, x6d
    public os5 f(int i) {
        return os5.c(this.c.getInsets(z6d.a(i)));
    }

    @Override // v6d, r6d, x6d
    public os5 g(int i) {
        return os5.c(this.c.getInsetsIgnoringVisibility(z6d.a(i)));
    }

    @Override // v6d, r6d, x6d
    public boolean p(int i) {
        return this.c.isVisible(z6d.a(i));
    }
}
