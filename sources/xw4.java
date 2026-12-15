// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xw4(Object obj, float f, float f2, float f3, byte b) {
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
                uw4 uw4Var = ((ex4) obj).b;
                uw4Var.d = f3 * floatValue;
                uw4Var.e = f2 * floatValue;
                uw4Var.i = floatValue * f;
                break;
            case 1:
                uh5 uh5Var = (uh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.z0 = go4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                uh5Var.s0 = f2 * floatValue2;
                uh5Var.t0 = f * floatValue2;
                uh5Var.invalidate();
                break;
            default:
                ouc oucVar = (ouc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oucVar.f1 = go4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                oucVar.Y0 = f2 * floatValue3;
                oucVar.Z0 = f * floatValue3;
                oucVar.s.invalidate();
                break;
        }
    }
}
