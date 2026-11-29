// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpc b;

    public /* synthetic */ vpc(wpc wpcVar, byte b) {
        this.a = b;
        this.b = wpcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wpc wpcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.d = intValue;
                wpcVar.e = intValue;
                wpcVar.f = intValue;
                wpcVar.h = intValue;
                wpcVar.n = intValue;
                wpcVar.invalidate();
                break;
            default:
                wpcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpcVar.d = hm.U1(floatValue, wpcVar.G, hm.L(56.0f));
                wpcVar.e = hm.U1(floatValue, wpcVar.G, hm.L(36.0f));
                wpcVar.f = hm.U1(floatValue, wpcVar.G, hm.L(60.0f));
                wpcVar.h = hm.U1(floatValue, wpcVar.G, hm.L(36.0f));
                wpcVar.n = hm.U1(floatValue, wpcVar.G, hm.L(64.0f));
                wpcVar.r = hm.U1(floatValue, 0, hm.L(50.0f));
                wpcVar.s = hm.U1(floatValue, 0, hm.L(20.0f));
                wpcVar.w = hm.U1(floatValue, 0, 0);
                wpcVar.x = hm.U1(floatValue, 0, hm.L(-20.0f));
                wpcVar.y = hm.U1(floatValue, 0, hm.L(-40.0f));
                wpcVar.invalidate();
                break;
        }
    }
}
