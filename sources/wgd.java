// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class wgd extends vgd {
    public static final bhd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = bhd.h(null, windowInsets);
    }

    public wgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
    }

    @Override // sgd, ygd
    public hx5 f(int i) {
        return hx5.c(this.c.getInsets(zgd.a(i)));
    }

    @Override // sgd, ygd
    public hx5 g(int i) {
        return hx5.c(this.c.getInsetsIgnoringVisibility(zgd.a(i)));
    }

    @Override // sgd, ygd
    public boolean p(int i) {
        return this.c.isVisible(zgd.a(i));
    }

    @Override // sgd, ygd
    public final void d(View view) {
    }
}
