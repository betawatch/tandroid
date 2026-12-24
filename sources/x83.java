// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x83 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d93 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float[] d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ x83(d93 d93Var, float f, float[] fArr, float f2, float f3, byte b) {
        this.a = b;
        this.b = d93Var;
        this.c = f;
        this.d = fArr;
        this.e = f2;
        this.f = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.f;
        float f2 = this.e;
        float[] fArr = this.d;
        float f3 = this.c;
        d93 d93Var = this.b;
        switch (b) {
            case 0:
                float z = rl4.z(f3, 1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                float f4 = fArr[0];
                float f5 = z / f4;
                fArr[0] = f4 * f5;
                d93Var.P.f(f5, f2, f);
                d93Var.r(false);
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = fArr[1];
                float f7 = (f3 * floatValue) - f6;
                fArr[1] = f6 + f7;
                float f8 = fArr[2];
                float f9 = (f2 * floatValue) - f8;
                fArr[2] = f8 + f9;
                b93 b93Var = d93Var.P;
                float f10 = fArr[0];
                b93Var.g(f7 * f10, f9 * f10);
                float f11 = ((f - 1.0f) * floatValue) + 1.0f;
                float f12 = fArr[0];
                float f13 = f11 / f12;
                fArr[0] = f12 * f13;
                d93Var.P.f(f13, 0.0f, 0.0f);
                d93Var.r(false);
                break;
        }
    }
}
