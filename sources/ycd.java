// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ycd extends zcd {
    public final WindowInsetsAnimation e;

    public ycd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static vw5 e(WindowInsetsAnimation.Bounds bounds) {
        return vw5.c(bounds.getUpperBound());
    }

    public static vw5 f(WindowInsetsAnimation.Bounds bounds) {
        return vw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ncd ncdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new xcd(ncdVar));
    }

    @Override // zcd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // zcd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // zcd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // zcd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
