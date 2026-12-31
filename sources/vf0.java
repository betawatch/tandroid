// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jd0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                wu1 wu1Var = (wu1) obj;
                wu1Var.Ua = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.q1.invalidate();
                break;
            case 2:
                ql2 ql2Var = (ql2) obj;
                ql2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ql2Var.p.invalidate();
                break;
            case 3:
                jl3 jl3Var = (jl3) obj;
                jl3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = jl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 4:
                tr3 tr3Var = (tr3) obj;
                tr3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr3Var.L = true;
                tr3Var.invalidate();
                break;
            case 5:
                ((yw5) obj).e.m1.G1();
                break;
            case 6:
                ((yx5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                jg7 jg7Var = (jg7) obj;
                jg7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    jg7Var.c[i].setTranslationX(pm.Y1(jg7Var.e, 0, -pm.M(62.0f)));
                    jg7Var.c[i].setVisibility(0);
                    float f = 0.0f;
                    jg7Var.c[i].setAlpha(pm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jg7Var.e));
                    jg7Var.d[i].setTranslationX(pm.Y1(jg7Var.e, 0, -pm.M(62.0f)));
                    jg7Var.d[i].setVisibility(0);
                    TextView textView = jg7Var.d[i];
                    float f2 = i == 0 ? 1.0f : 0.0f;
                    if (i == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(pm.V1(f2, f, jg7Var.e));
                    i++;
                }
                break;
            case 9:
                xp8 xp8Var = (xp8) obj;
                xp8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xp8Var.e();
                break;
            case 10:
                ((tp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                e7a e7aVar = (e7a) obj;
                e7aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e7aVar.invalidate();
                break;
            case 12:
                wla wlaVar = (wla) obj;
                wlaVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wlaVar.invalidate();
                break;
            case 13:
                kta ktaVar = (kta) obj;
                ktaVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ktaVar.L = true;
                ktaVar.invalidate();
                break;
            case 14:
                ((kxe) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                urf urfVar = (urf) obj;
                View[] viewArr = urfVar.e;
                if (urfVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    urfVar.c = abs;
                    krf krfVar = urfVar.Q;
                    if (krfVar != null) {
                        krfVar.g(abs, urfVar.d, urfVar.b);
                    }
                }
                urfVar.v(false);
                break;
            default:
                wsf wsfVar = (wsf) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wsfVar.N = floatValue;
                vsf vsfVar = wsfVar.m0;
                if (vsfVar != null) {
                    ((ysf) vsfVar).b.h0.d(wsfVar.T, floatValue);
                }
                wsfVar.invalidate();
                break;
        }
    }
}
