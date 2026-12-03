// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class z8d extends y8d {
    public static final e9d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = e9d.h(null, windowInsets);
    }

    public z8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
    }

    @Override // v8d, b9d
    public fu5 f(int i) {
        return fu5.c(this.c.getInsets(c9d.a(i)));
    }

    @Override // v8d, b9d
    public fu5 g(int i) {
        return fu5.c(this.c.getInsetsIgnoringVisibility(c9d.a(i)));
    }

    @Override // v8d, b9d
    public boolean p(int i) {
        return this.c.isVisible(c9d.a(i));
    }

    @Override // v8d, b9d
    public final void d(View view) {
    }
}
