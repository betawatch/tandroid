// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class w9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qba b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ w9a(qba qbaVar, boolean z, byte b) {
        this.a = b;
        this.b = qbaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                oaa oaaVar = qbaVar.l0;
                eaa eaaVar = qbaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                oaaVar.setAlpha(f);
                oaaVar.setTranslationY(nm.M(8.0f) * floatValue);
                eaaVar.setAlpha(floatValue);
                eaaVar.setTranslationY(nm.M(8.0f) * f);
                qbaVar.n0.setAlpha(eaaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                qbaVar.n0.setAlpha(qbaVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
