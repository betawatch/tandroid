// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xnf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aof b;

    public /* synthetic */ xnf(aof aofVar, byte b) {
        this.a = b;
        this.b = aofVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aof aofVar = this.b;
        switch (b) {
            case 0:
                aofVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aofVar.invalidate();
                break;
            case 1:
                aofVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                aofVar.invalidate();
                break;
            case 2:
                aofVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                aofVar.invalidate();
                break;
            default:
                aofVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                aofVar.invalidate();
                break;
        }
    }
}
