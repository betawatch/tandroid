// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al3 b;

    public /* synthetic */ yk3(al3 al3Var, byte b) {
        this.a = b;
        this.b = al3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        al3 al3Var = this.b;
        switch (b) {
            case 0:
                al3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                al3Var.requestLayout();
                dt2 dt2Var = al3Var.c;
                if (dt2Var != null) {
                    dt2Var.accept(Float.valueOf(al3Var.a));
                    break;
                }
                break;
            default:
                al3Var.getClass();
                al3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                al3Var.requestLayout();
                dt2 dt2Var2 = al3Var.c;
                if (dt2Var2 != null) {
                    dt2Var2.accept(Float.valueOf(al3Var.a));
                    break;
                }
                break;
        }
    }
}
