// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zw4(Object obj, float f, float f2, float f3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        float f3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ww4 ww4Var = ((gx4) obj).b;
                ww4Var.d = f3 * floatValue;
                ww4Var.e = f2 * floatValue;
                ww4Var.i = floatValue * f;
                break;
            case 1:
                wh5 wh5Var = (wh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh5Var.z0 = io4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                wh5Var.s0 = f2 * floatValue2;
                wh5Var.t0 = f * floatValue2;
                wh5Var.invalidate();
                break;
            default:
                wuc wucVar = (wuc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wucVar.f1 = io4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                wucVar.Y0 = f2 * floatValue3;
                wucVar.Z0 = f * floatValue3;
                wucVar.s.invalidate();
                break;
        }
    }
}
