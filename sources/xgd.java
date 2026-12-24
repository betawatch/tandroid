// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xgd extends wgd {
    public static final bhd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = bhd.h(null, windowInsets);
    }

    public xgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
    }

    @Override // wgd, sgd, ygd
    public hx5 f(int i) {
        return hx5.c(this.c.getInsets(ahd.a(i)));
    }

    @Override // wgd, sgd, ygd
    public hx5 g(int i) {
        return hx5.c(this.c.getInsetsIgnoringVisibility(ahd.a(i)));
    }

    @Override // wgd, sgd, ygd
    public boolean p(int i) {
        return this.c.isVisible(ahd.a(i));
    }
}
