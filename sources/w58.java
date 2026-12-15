// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ w58(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final b68 b68Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                b68Var.f.f(new Runnable() { // from class: v58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        b68 b68Var2 = b68Var;
                        switch (b3) {
                            case 0:
                                b68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var = b68Var2.a;
                                if (iv8Var != null) {
                                    iv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                b68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var2 = b68Var2.a;
                                if (iv8Var2 != null) {
                                    iv8Var2.o2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                b68Var.f.f(new Runnable() { // from class: v58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        b68 b68Var2 = b68Var;
                        switch (b32) {
                            case 0:
                                b68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var = b68Var2.a;
                                if (iv8Var != null) {
                                    iv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                b68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var2 = b68Var2.a;
                                if (iv8Var2 != null) {
                                    iv8Var2.o2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
