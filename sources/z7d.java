// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class z7d extends y7d {
    public static final e8d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = e8d.h(null, windowInsets);
    }

    public z7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
    }

    @Override // v7d, b8d
    public lt5 f(int i) {
        return lt5.c(this.c.getInsets(c8d.a(i)));
    }

    @Override // v7d, b8d
    public lt5 g(int i) {
        return lt5.c(this.c.getInsetsIgnoringVisibility(c8d.a(i)));
    }

    @Override // v7d, b8d
    public boolean p(int i) {
        return this.c.isVisible(c8d.a(i));
    }

    @Override // v7d, b8d
    public final void d(View view) {
    }
}
