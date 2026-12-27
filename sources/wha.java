// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wha implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pja b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wha(pja pjaVar, boolean z, byte b) {
        this.a = b;
        this.b = pjaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        pja pjaVar = this.b;
        switch (b) {
            case 0:
                nia niaVar = pjaVar.l0;
                dia diaVar = pjaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                niaVar.setAlpha(f);
                niaVar.setTranslationY(an.M(8.0f) * floatValue);
                diaVar.setAlpha(floatValue);
                diaVar.setTranslationY(an.M(8.0f) * f);
                pjaVar.n0.setAlpha(diaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                pjaVar.n0.setAlpha(pjaVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
