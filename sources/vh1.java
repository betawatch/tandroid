// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh1 b;

    public /* synthetic */ vh1(wh1 wh1Var, byte b) {
        this.a = b;
        this.b = wh1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wh1 wh1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh1Var.n = floatValue;
                wh1Var.f.setTranslationX(floatValue * cn.M(16.0f));
                wh1Var.d.setAlpha(wh1Var.n);
                break;
            default:
                wh1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = l8c.t6;
                h8c h8cVar = wh1Var.b;
                int f = or2.f(wh1Var.J, l8c.u0(i, h8cVar), l8c.u0(l8c.h6, h8cVar));
                wh1Var.e.b(f);
                wh1Var.f.setTextColor(f);
                break;
        }
    }
}
