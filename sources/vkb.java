// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vkb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykb b;

    public /* synthetic */ vkb(ykb ykbVar, byte b) {
        this.a = b;
        this.b = ykbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ykb ykbVar = this.b;
        switch (b) {
            case 0:
                ykbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ykbVar.invalidate();
                break;
            case 1:
                ykbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ykbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ykbVar.invalidate();
                break;
        }
    }
}
