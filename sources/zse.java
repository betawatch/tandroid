// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zse implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ate b;

    public /* synthetic */ zse(ate ateVar, byte b) {
        this.a = b;
        this.b = ateVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ate ateVar = this.b;
        switch (b) {
            case 0:
                ateVar.getClass();
                ateVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ateVar.a(ateVar.V, ateVar.W);
                break;
            default:
                ateVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ateVar.invalidate();
                break;
        }
    }
}
