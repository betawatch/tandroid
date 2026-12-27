// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;

    public /* synthetic */ zw7(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ax7 ax7Var = this.b;
        switch (b) {
            case 0:
                ax7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ax7Var.n = floatValue;
                View view = ax7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - ax7Var.n);
                view.setScaleY(1.0f - ax7Var.n);
                ax7Var.c.setColorFilter(new PorterDuffColorFilter(fr2.f(ax7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                ax7Var.a.invalidate();
                break;
        }
    }
}
