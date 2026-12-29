// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x3g extends w3g {
    public static final b4g s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = b4g.h(null, windowInsets);
    }

    public x3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
    }

    @Override // w3g, s3g, y3g
    public ex5 f(int i) {
        return ex5.c(this.c.getInsets(a4g.a(i)));
    }

    @Override // w3g, s3g, y3g
    public ex5 g(int i) {
        return ex5.c(this.c.getInsetsIgnoringVisibility(a4g.a(i)));
    }

    @Override // w3g, s3g, y3g
    public boolean p(int i) {
        return this.c.isVisible(a4g.a(i));
    }
}
