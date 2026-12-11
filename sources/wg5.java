// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg5 b;

    public /* synthetic */ wg5(zg5 zg5Var, byte b) {
        this.a = b;
        this.b = zg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zg5 zg5Var = this.b;
        switch (b) {
            case 0:
                zg5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.invalidate();
                break;
            default:
                zg5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.c = floatValue;
                xe5 xe5Var = zg5Var.k0;
                xe5Var.q3.setAlpha(1.0f - floatValue);
                rd5 rd5Var = xe5Var.D1;
                rd5Var.setAlpha((1.0f - xe5Var.P3.c) * (rd5Var.getTag() != null ? 1.0f : 0.0f));
                xe5Var.t1(xe5Var.o2);
                zg5Var.j();
                break;
        }
    }
}
