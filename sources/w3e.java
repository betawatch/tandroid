// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w3e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y3e b;

    public /* synthetic */ w3e(y3e y3eVar, byte b) {
        this.a = b;
        this.b = y3eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y3e y3eVar = this.b;
        switch (b) {
            case 0:
                y3eVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y3eVar.h();
                y3eVar.g();
                break;
            default:
                y3eVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                y3eVar.h.invalidate();
                break;
        }
    }
}
