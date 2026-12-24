// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7c b;

    public /* synthetic */ z6c(a7c a7cVar, byte b) {
        this.a = b;
        this.b = a7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a7c a7cVar = this.b;
        switch (b) {
            case 0:
                a7cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.invalidate();
                break;
            case 1:
                a7cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.invalidate();
                break;
            case 2:
                a7cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.s = floatValue;
                a7cVar.x = (int) ((a7cVar.h * floatValue) + 0.0f);
                a7cVar.invalidate();
                break;
            default:
                a7cVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.y = a7cVar.r + ((int) Math.ceil((a7cVar.n - r0) * r4));
                a7cVar.invalidate();
                break;
        }
    }
}
