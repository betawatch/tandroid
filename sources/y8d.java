// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
