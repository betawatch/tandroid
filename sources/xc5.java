// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xc5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad5 b;

    public /* synthetic */ xc5(ad5 ad5Var, byte b) {
        this.a = b;
        this.b = ad5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ad5 ad5Var = this.b;
        switch (b) {
            case 0:
                ad5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ad5Var.i();
                yc5 yc5Var = ad5Var.a;
                if (yc5Var.getParent() != null) {
                    ad5Var.n.updateViewLayout(yc5Var, ad5Var.s);
                    break;
                }
                break;
            default:
                ad5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yc5 yc5Var2 = ad5Var.a;
                if (yc5Var2.getParent() != null) {
                    ad5Var.n.updateViewLayout(yc5Var2, ad5Var.s);
                    break;
                }
                break;
        }
    }
}
