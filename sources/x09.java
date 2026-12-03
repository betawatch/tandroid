// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
