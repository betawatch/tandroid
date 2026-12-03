// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class z8d extends y8d {
    public static final d9d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = d9d.h(null, windowInsets);
    }

    public z8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override // y8d, u8d, a9d
    public gu5 f(int i) {
        return gu5.c(this.c.getInsets(c9d.a(i)));
    }

    @Override // y8d, u8d, a9d
    public gu5 g(int i) {
        return gu5.c(this.c.getInsetsIgnoringVisibility(c9d.a(i)));
    }

    @Override // y8d, u8d, a9d
    public boolean p(int i) {
        return this.c.isVisible(c9d.a(i));
    }
}
