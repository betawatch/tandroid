// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wjf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;

    public /* synthetic */ wjf(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.getClass();
                yjfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                yjfVar.a0.c();
                break;
            case 1:
                yjfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yjfVar.invalidate();
                yjfVar.a0.c();
                break;
            case 2:
                yjfVar.getClass();
                yjfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                yjfVar.a0.c();
                break;
            case 3:
                yjfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                break;
            case 4:
                yjfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                break;
            default:
                yjfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                break;
        }
    }
}
