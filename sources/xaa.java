// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xaa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aba b;

    public /* synthetic */ xaa(aba abaVar, byte b) {
        this.a = b;
        this.b = abaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aba abaVar = this.b;
        switch (b) {
            case 0:
                abaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.a0.l0.invalidate();
                break;
            case 1:
                abaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.a0.l0.invalidate();
                break;
            default:
                abaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.a0.l0.invalidate();
                break;
        }
    }
}
