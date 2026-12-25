// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b9d b;

    public /* synthetic */ y8d(b9d b9dVar, byte b) {
        this.a = b;
        this.b = b9dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b9d b9dVar = this.b;
        switch (b) {
            case 0:
                b9dVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b9dVar.invalidate();
                break;
            case 1:
                b9dVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b9dVar.invalidate();
                break;
            case 2:
                b9dVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b9dVar.invalidate();
                break;
            default:
                b9dVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b9dVar.invalidate();
                break;
        }
    }
}
