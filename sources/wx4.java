// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
