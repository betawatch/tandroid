// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em7 b;

    public /* synthetic */ zv1(em7 em7Var, byte b) {
        this.a = b;
        this.b = em7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        em7 em7Var = this.b;
        switch (b) {
            case 0:
                em7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                em7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                em7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
