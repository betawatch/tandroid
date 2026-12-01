// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class yfb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;

    public /* synthetic */ yfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.d1.m();
                break;
            default:
                vgbVar.n0();
                break;
        }
    }
}
