// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class v6d extends u6d {
    public static final a7d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = a7d.h(null, windowInsets);
    }

    public v6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
    }

    @Override // r6d, x6d
    public os5 f(int i) {
        return os5.c(this.c.getInsets(y6d.a(i)));
    }

    @Override // r6d, x6d
    public os5 g(int i) {
        return os5.c(this.c.getInsetsIgnoringVisibility(y6d.a(i)));
    }

    @Override // r6d, x6d
    public boolean p(int i) {
        return this.c.isVisible(y6d.a(i));
    }

    @Override // r6d, x6d
    public final void d(View view) {
    }
}
