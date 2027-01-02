// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vag extends wag {
    public final WindowInsetsAnimation e;

    public vag(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static wr5 e(WindowInsetsAnimation.Bounds bounds) {
        return wr5.c(bounds.getUpperBound());
    }

    public static wr5 f(WindowInsetsAnimation.Bounds bounds) {
        return wr5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, jag jagVar) {
        frameLayout.setWindowInsetsAnimationCallback(new uag(jagVar));
    }

    @Override // wag
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // wag
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // wag
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // wag
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
