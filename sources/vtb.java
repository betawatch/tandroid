// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vtb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytb b;

    public /* synthetic */ vtb(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                kub kubVar = ytbVar.m0;
                kubVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar.V();
                break;
            default:
                kub kubVar2 = ytbVar.m0;
                kubVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar2.V();
                break;
        }
    }
}
