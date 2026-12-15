// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class zcd extends ycd {
    public static final edd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = edd.h(null, windowInsets);
    }

    public zcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
    }

    @Override // vcd, bdd
    public sw5 f(int i) {
        return sw5.c(this.c.getInsets(cdd.a(i)));
    }

    @Override // vcd, bdd
    public sw5 g(int i) {
        return sw5.c(this.c.getInsetsIgnoringVisibility(cdd.a(i)));
    }

    @Override // vcd, bdd
    public boolean p(int i) {
        return this.c.isVisible(cdd.a(i));
    }

    @Override // vcd, bdd
    public final void d(View view) {
    }
}
