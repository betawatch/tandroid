// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
