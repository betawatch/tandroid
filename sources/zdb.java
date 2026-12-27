// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zdb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ceb b;

    public /* synthetic */ zdb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                cebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cebVar.d(cebVar.f0);
                break;
            case 1:
                float y = w50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                cebVar.E0 = y;
                FrameLayout frameLayout = cebVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(cebVar.E0);
                cebVar.invalidate();
                break;
            default:
                cebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cebVar.d(cebVar.f0);
                break;
        }
    }
}
