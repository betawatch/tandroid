// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv8 b;

    public /* synthetic */ xu8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.invalidate();
                break;
            case 1:
                cv8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = cv8Var.J + ul.M(28.0f);
                float M2 = cv8Var.K + ul.M(52.0f);
                float f = cv8Var.E;
                cv8Var.H = M - (M * f);
                cv8Var.I = M2 - (f * M2);
                cv8Var.invalidate();
                break;
            case 2:
                cv8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (ul.q.x - ul.M(36.0f)) - ul.M(52.0f);
                av8 av8Var = cv8Var.c;
                av8Var.getLayoutParams().width = ul.M(52.0f) + ((int) (M3 * cv8Var.F));
                av8Var.requestLayout();
                break;
            default:
                cv8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.e();
                break;
        }
    }
}
