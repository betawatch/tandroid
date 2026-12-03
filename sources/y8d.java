// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
    public gu5 f(int i) {
        return gu5.c(this.c.getInsets(b9d.a(i)));
    }

    @Override // u8d, a9d
    public gu5 g(int i) {
        return gu5.c(this.c.getInsetsIgnoringVisibility(b9d.a(i)));
    }

    @Override // u8d, a9d
    public boolean p(int i) {
        return this.c.isVisible(b9d.a(i));
    }

    @Override // u8d, a9d
    public final void d(View view) {
    }
}
