// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wia implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zia b;

    public /* synthetic */ wia(zia ziaVar, byte b) {
        this.a = b;
        this.b = ziaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zia ziaVar = this.b;
        switch (b) {
            case 0:
                ziaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ziaVar.a0.l0.invalidate();
                break;
            case 1:
                ziaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ziaVar.a0.l0.invalidate();
                break;
            default:
                ziaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ziaVar.a0.l0.invalidate();
                break;
        }
    }
}
