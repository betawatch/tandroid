// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yvf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwf b;

    public /* synthetic */ yvf(bwf bwfVar, byte b) {
        this.a = b;
        this.b = bwfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bwf bwfVar = this.b;
        switch (b) {
            case 0:
                bwfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bwfVar.invalidate();
                break;
            case 1:
                bwfVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bwfVar.invalidate();
                break;
            case 2:
                bwfVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bwfVar.invalidate();
                break;
            default:
                bwfVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bwfVar.invalidate();
                break;
        }
    }
}
