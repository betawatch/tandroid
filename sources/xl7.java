// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl7 b;

    public /* synthetic */ xl7(yl7 yl7Var, byte b) {
        this.a = b;
        this.b = yl7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl7 yl7Var = this.b;
        switch (b) {
            case 0:
                yl7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl7Var.n = floatValue;
                View view = yl7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - yl7Var.n);
                view.setScaleY(1.0f - yl7Var.n);
                yl7Var.c.setColorFilter(new PorterDuffColorFilter(co2.f(yl7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                yl7Var.a.invalidate();
                break;
        }
    }
}
