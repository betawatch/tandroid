// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xab implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ abb b;

    public /* synthetic */ xab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abbVar.invalidate();
                break;
            case 1:
                abbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                abbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abbVar.invalidate();
                break;
        }
    }
}
