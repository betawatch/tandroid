// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c68 b;

    public /* synthetic */ x58(c68 c68Var, byte b) {
        this.a = b;
        this.b = c68Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final c68 c68Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                c68Var.f.f(new Runnable() { // from class: w58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        c68 c68Var2 = c68Var;
                        switch (b3) {
                            case 0:
                                c68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var = c68Var2.a;
                                if (jv8Var != null) {
                                    jv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                c68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var2 = c68Var2.a;
                                if (jv8Var2 != null) {
                                    jv8Var2.o2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                c68Var.f.f(new Runnable() { // from class: w58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        c68 c68Var2 = c68Var;
                        switch (b32) {
                            case 0:
                                c68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var = c68Var2.a;
                                if (jv8Var != null) {
                                    jv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                c68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var2 = c68Var2.a;
                                if (jv8Var2 != null) {
                                    jv8Var2.o2();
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
