// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y7d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8d b;

    public /* synthetic */ y7d(b8d b8dVar, byte b) {
        this.a = b;
        this.b = b8dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b8d b8dVar = this.b;
        switch (b) {
            case 0:
                b8dVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b8dVar.invalidate();
                break;
            case 1:
                b8dVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b8dVar.invalidate();
                break;
            case 2:
                b8dVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b8dVar.invalidate();
                break;
            default:
                b8dVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b8dVar.invalidate();
                break;
        }
    }
}
