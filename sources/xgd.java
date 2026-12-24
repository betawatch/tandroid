// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
