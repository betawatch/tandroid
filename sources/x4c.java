// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x4c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y4c b;

    public /* synthetic */ x4c(y4c y4cVar, byte b) {
        this.a = b;
        this.b = y4cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y4c y4cVar = this.b;
        switch (b) {
            case 0:
                y4cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.invalidate();
                break;
            case 1:
                y4cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.invalidate();
                break;
            case 2:
                y4cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.s = floatValue;
                y4cVar.x = (int) ((y4cVar.h * floatValue) + 0.0f);
                y4cVar.invalidate();
                break;
            default:
                y4cVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.y = y4cVar.r + ((int) Math.ceil((y4cVar.n - r0) * r4));
                y4cVar.invalidate();
                break;
        }
    }
}
