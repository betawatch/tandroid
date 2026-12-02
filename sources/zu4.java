// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu4(Object obj, float f, float f2, float f3, byte b) {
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
                wu4 wu4Var = ((gv4) obj).b;
                wu4Var.d = f3 * floatValue;
                wu4Var.e = f2 * floatValue;
                wu4Var.i = floatValue * f;
                break;
            case 1:
                me5 me5Var = (me5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.z0 = nf4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                me5Var.s0 = f2 * floatValue2;
                me5Var.t0 = f * floatValue2;
                me5Var.invalidate();
                break;
            default:
                vpc vpcVar = (vpc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vpcVar.f1 = nf4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                vpcVar.Y0 = f2 * floatValue3;
                vpcVar.Z0 = f * floatValue3;
                vpcVar.s.invalidate();
                break;
        }
    }
}
