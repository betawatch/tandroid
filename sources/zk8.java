// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl8 b;

    public /* synthetic */ zk8(bl8 bl8Var, byte b) {
        this.a = b;
        this.b = bl8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bl8 bl8Var = this.b;
        switch (b) {
            case 0:
                bl8Var.getClass();
                bl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl8Var.invalidate();
                break;
            default:
                bl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl8Var.invalidate();
                break;
        }
    }
}
