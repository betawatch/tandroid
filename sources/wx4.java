// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wx4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn0 b;

    public /* synthetic */ wx4(jn0 jn0Var, byte b) {
        this.a = b;
        this.b = jn0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jn0 jn0Var = this.b;
        switch (b) {
            case 0:
                ((hy4) jn0Var.c).invalidate();
                break;
            default:
                ((hy4) jn0Var.c).invalidate();
                break;
        }
    }
}
