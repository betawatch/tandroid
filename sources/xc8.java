// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd8 b;

    public /* synthetic */ xc8(cd8 cd8Var, byte b) {
        this.a = b;
        this.b = cd8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final cd8 cd8Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                cd8Var.f.f(new Runnable() { // from class: wc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        cd8 cd8Var2 = cd8Var;
                        switch (b3) {
                            case 0:
                                cd8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                d79 d79Var = cd8Var2.a;
                                if (d79Var != null) {
                                    d79Var.n2();
                                    break;
                                }
                                break;
                            default:
                                cd8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                d79 d79Var2 = cd8Var2.a;
                                if (d79Var2 != null) {
                                    d79Var2.n2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cd8Var.f.f(new Runnable() { // from class: wc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        cd8 cd8Var2 = cd8Var;
                        switch (b32) {
                            case 0:
                                cd8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                d79 d79Var = cd8Var2.a;
                                if (d79Var != null) {
                                    d79Var.n2();
                                    break;
                                }
                                break;
                            default:
                                cd8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                d79 d79Var2 = cd8Var2.a;
                                if (d79Var2 != null) {
                                    d79Var2.n2();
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
