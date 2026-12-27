// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce8 b;

    public /* synthetic */ xd8(ce8 ce8Var, byte b) {
        this.a = b;
        this.b = ce8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                ce8Var.f.f(new Runnable() { // from class: wd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        ce8 ce8Var2 = ce8Var;
                        switch (b3) {
                            case 0:
                                ce8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var = ce8Var2.a;
                                if (c89Var != null) {
                                    c89Var.n2();
                                    break;
                                }
                                break;
                            default:
                                ce8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var2 = ce8Var2.a;
                                if (c89Var2 != null) {
                                    c89Var2.n2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ce8Var.f.f(new Runnable() { // from class: wd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        ce8 ce8Var2 = ce8Var;
                        switch (b32) {
                            case 0:
                                ce8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var = ce8Var2.a;
                                if (c89Var != null) {
                                    c89Var.n2();
                                    break;
                                }
                                break;
                            default:
                                ce8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var2 = ce8Var2.a;
                                if (c89Var2 != null) {
                                    c89Var2.n2();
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
