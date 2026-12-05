// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z1b b;

    public /* synthetic */ w1b(z1b z1bVar, byte b) {
        this.a = b;
        this.b = z1bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z1b z1bVar = this.b;
        switch (b) {
            case 0:
                z1bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1bVar.d(z1bVar.b0);
                break;
            case 1:
                float x = a10.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                z1bVar.A0 = x;
                FrameLayout frameLayout = z1bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(z1bVar.A0);
                z1bVar.invalidate();
                break;
            default:
                z1bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1bVar.d(z1bVar.b0);
                break;
        }
    }
}
