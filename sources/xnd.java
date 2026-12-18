// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class xnd extends wnd {
    public static final cod r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = cod.h(null, windowInsets);
    }

    public xnd(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
    }

    @Override // tnd, znd
    public u16 f(int i) {
        return u16.c(this.c.getInsets(aod.a(i)));
    }

    @Override // tnd, znd
    public u16 g(int i) {
        return u16.c(this.c.getInsetsIgnoringVisibility(aod.a(i)));
    }

    @Override // tnd, znd
    public boolean p(int i) {
        return this.c.isVisible(aod.a(i));
    }

    @Override // tnd, znd
    public final void d(View view) {
    }
}
