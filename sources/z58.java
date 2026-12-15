// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e68 b;

    public /* synthetic */ z58(e68 e68Var, byte b) {
        this.a = b;
        this.b = e68Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final e68 e68Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                e68Var.f.f(new Runnable() { // from class: y58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        e68 e68Var2 = e68Var;
                        switch (b3) {
                            case 0:
                                e68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var = e68Var2.a;
                                if (lv8Var != null) {
                                    lv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                e68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var2 = e68Var2.a;
                                if (lv8Var2 != null) {
                                    lv8Var2.o2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                e68Var.f.f(new Runnable() { // from class: y58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        e68 e68Var2 = e68Var;
                        switch (b32) {
                            case 0:
                                e68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var = e68Var2.a;
                                if (lv8Var != null) {
                                    lv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                e68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var2 = e68Var2.a;
                                if (lv8Var2 != null) {
                                    lv8Var2.o2();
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
