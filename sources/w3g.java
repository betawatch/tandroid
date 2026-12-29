// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class w3g extends v3g {
    public static final b4g r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = b4g.h(null, windowInsets);
    }

    public w3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
    }

    @Override // s3g, y3g
    public ex5 f(int i) {
        return ex5.c(this.c.getInsets(z3g.a(i)));
    }

    @Override // s3g, y3g
    public ex5 g(int i) {
        return ex5.c(this.c.getInsetsIgnoringVisibility(z3g.a(i)));
    }

    @Override // s3g, y3g
    public boolean p(int i) {
        return this.c.isVisible(z3g.a(i));
    }

    @Override // s3g, y3g
    public final void d(View view) {
    }
}
