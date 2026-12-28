// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay b;

    public /* synthetic */ xx(ay ayVar, byte b) {
        this.a = b;
        this.b = ayVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ay ayVar = this.b;
        switch (b) {
            case 0:
                ayVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ayVar.c.invalidate();
                ayVar.u();
                ayVar.r();
                break;
            case 1:
                ayVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ayVar.A();
                ayVar.u();
                ayVar.r();
                break;
            default:
                ayVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!ayVar.n) {
                    ayVar.A();
                }
                ayVar.u();
                ayVar.r();
                break;
        }
    }
}
