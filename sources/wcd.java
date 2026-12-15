// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wcd extends xcd {
    public final WindowInsetsAnimation e;

    public wcd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static uw5 e(WindowInsetsAnimation.Bounds bounds) {
        return uw5.c(bounds.getUpperBound());
    }

    public static uw5 f(WindowInsetsAnimation.Bounds bounds) {
        return uw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, lcd lcdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new vcd(lcdVar));
    }

    @Override // xcd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // xcd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // xcd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // xcd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
