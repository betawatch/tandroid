// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wga implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wga(pia piaVar, boolean z, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                nha nhaVar = piaVar.l0;
                dha dhaVar = piaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                nhaVar.setAlpha(f);
                nhaVar.setTranslationY(an.M(8.0f) * floatValue);
                dhaVar.setAlpha(floatValue);
                dhaVar.setTranslationY(an.M(8.0f) * f);
                piaVar.n0.setAlpha(dhaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                piaVar.n0.setAlpha(piaVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
