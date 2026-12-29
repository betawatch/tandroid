// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;

    public /* synthetic */ v78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final a88 a88Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                a88Var.f.f(new Runnable() { // from class: u78
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a88 a88Var2 = a88Var;
                        switch (b3) {
                            case 0:
                                a88Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var = a88Var2.a;
                                if (v87Var != null) {
                                    v87Var.b0();
                                    break;
                                }
                                break;
                            default:
                                a88Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var2 = a88Var2.a;
                                if (v87Var2 != null) {
                                    v87Var2.b0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                a88Var.f.f(new Runnable() { // from class: u78
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a88 a88Var2 = a88Var;
                        switch (b32) {
                            case 0:
                                a88Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var = a88Var2.a;
                                if (v87Var != null) {
                                    v87Var.b0();
                                    break;
                                }
                                break;
                            default:
                                a88Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var2 = a88Var2.a;
                                if (v87Var2 != null) {
                                    v87Var2.b0();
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
