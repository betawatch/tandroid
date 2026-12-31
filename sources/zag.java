// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zag extends abg {
    public final WindowInsetsAnimation e;

    public zag(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static ut5 e(WindowInsetsAnimation.Bounds bounds) {
        return ut5.c(bounds.getUpperBound());
    }

    public static ut5 f(WindowInsetsAnimation.Bounds bounds) {
        return ut5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, oag oagVar) {
        frameLayout.setWindowInsetsAnimationCallback(new yag(oagVar));
    }

    @Override // abg
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // abg
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // abg
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // abg
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
