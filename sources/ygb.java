// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ygb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fhb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ ygb(fhb fhbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = fhbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fhbVar.setScrollY((int) bm.U1(f2, 0.0f, floatValue));
                ehb ehbVar = fhbVar.b0;
                ehbVar.x = bm.U1(f, 0.0f, floatValue);
                ehbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fhbVar.setScrollY((int) bm.U1(f2, Math.min((fhbVar.getMeasuredHeight() - fhbVar.u0) - bm.M(64.0f), fhbVar.r0.getBottom() - fhbVar.getMeasuredHeight()), floatValue2));
                ehb ehbVar2 = fhbVar.b0;
                ehbVar2.x = bm.U1(f, 1.0f, floatValue2);
                ehbVar2.invalidate();
                break;
        }
    }
}
