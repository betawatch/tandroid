// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zgb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ chb b;

    public /* synthetic */ zgb(chb chbVar, byte b) {
        this.a = b;
        this.b = chbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        chb chbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = chbVar.y0;
                ohbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.V();
                break;
            default:
                ohb ohbVar2 = chbVar.y0;
                ohbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar2.V();
                break;
        }
    }
}
