// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xg0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ge0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                wx1 wx1Var = (wx1) obj;
                wx1Var.Ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.q1.invalidate();
                break;
            case 2:
                yp2 yp2Var = (yp2) obj;
                yp2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yp2Var.p.invalidate();
                break;
            case 3:
                eq3 eq3Var = (eq3) obj;
                eq3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = eq3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 4:
                ow3 ow3Var = (ow3) obj;
                ow3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ow3Var.L = true;
                ow3Var.invalidate();
                break;
            case 5:
                ((g66) obj).e.m1.G1();
                break;
            case 6:
                ((f76) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                fq7 fq7Var = (fq7) obj;
                fq7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    fq7Var.c[i].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    fq7Var.c[i].setVisibility(0);
                    float f = 0.0f;
                    fq7Var.c[i].setAlpha(cn.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, fq7Var.e));
                    fq7Var.d[i].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    fq7Var.d[i].setVisibility(0);
                    TextView textView = fq7Var.d[i];
                    float f2 = i == 0 ? 1.0f : 0.0f;
                    if (i == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(cn.V1(f2, f, fq7Var.e));
                    i++;
                }
                break;
            case 9:
                r09 r09Var = (r09) obj;
                r09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r09Var.e();
                break;
            case 10:
                ((n09) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                tka tkaVar = (tka) obj;
                tkaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tkaVar.invalidate();
                break;
            case 12:
                d1b d1bVar = (d1b) obj;
                d1bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1bVar.invalidate();
                break;
            case 13:
                r8b r8bVar = (r8b) obj;
                r8bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8bVar.L = true;
                r8bVar.invalidate();
                break;
            case 14:
                ((y9c) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                o4d o4dVar = (o4d) obj;
                View[] viewArr = o4dVar.e;
                if (o4dVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    o4dVar.c = abs;
                    e4d e4dVar = o4dVar.Q;
                    if (e4dVar != null) {
                        e4dVar.g(abs, o4dVar.d, o4dVar.b);
                    }
                }
                o4dVar.x(false);
                break;
            default:
                o5d o5dVar = (o5d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5dVar.N = floatValue;
                n5d n5dVar = o5dVar.m0;
                if (n5dVar != null) {
                    ((q5d) n5dVar).b.h0.d(o5dVar.T, floatValue);
                }
                o5dVar.invalidate();
                break;
        }
    }
}
