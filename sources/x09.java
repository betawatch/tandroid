// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c19 b;

    public /* synthetic */ x09(c19 c19Var, byte b) {
        this.a = b;
        this.b = c19Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c19 c19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c19Var.R = floatValue;
                c19Var.r.setUseGyroscope(floatValue);
                break;
            default:
                c19Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c19Var.e();
                break;
        }
    }
}
