// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class y8d extends x8d {
    public static final d9d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = d9d.h(null, windowInsets);
    }

    public y8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override // u8d, a9d
    public eu5 f(int i) {
        return eu5.c(this.c.getInsets(b9d.a(i)));
    }

    @Override // u8d, a9d
    public eu5 g(int i) {
        return eu5.c(this.c.getInsetsIgnoringVisibility(b9d.a(i)));
    }

    @Override // u8d, a9d
    public boolean p(int i) {
        return this.c.isVisible(b9d.a(i));
    }

    @Override // u8d, a9d
    public final void d(View view) {
    }
}
