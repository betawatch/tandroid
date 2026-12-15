// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xgb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ xgb(ehb ehbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = ehbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ehbVar.setScrollY((int) bm.U1(f2, 0.0f, floatValue));
                dhb dhbVar = ehbVar.b0;
                dhbVar.x = bm.U1(f, 0.0f, floatValue);
                dhbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ehbVar.setScrollY((int) bm.U1(f2, Math.min((ehbVar.getMeasuredHeight() - ehbVar.u0) - bm.M(64.0f), ehbVar.r0.getBottom() - ehbVar.getMeasuredHeight()), floatValue2));
                dhb dhbVar2 = ehbVar.b0;
                dhbVar2.x = bm.U1(f, 1.0f, floatValue2);
                dhbVar2.invalidate();
                break;
        }
    }
}
