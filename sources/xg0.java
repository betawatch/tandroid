// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ge0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                yx1 yx1Var = (yx1) obj;
                yx1Var.Ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.q1.invalidate();
                break;
            case 2:
                aq2 aq2Var = (aq2) obj;
                aq2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq2Var.p.invalidate();
                break;
            case 3:
                gq3 gq3Var = (gq3) obj;
                gq3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = gq3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 4:
                qw3 qw3Var = (qw3) obj;
                qw3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qw3Var.L = true;
                qw3Var.invalidate();
                break;
            case 5:
                bea beaVar = ((j66) obj).e.m1;
                int i = beaVar.G1;
                if (i != -1 && (view = beaVar.H1) != null) {
                    beaVar.t1(i, view);
                    beaVar.invalidate();
                    break;
                }
                break;
            case 6:
                ((i76) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                sq7 sq7Var = (sq7) obj;
                sq7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    sq7Var.c[i2].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    sq7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    sq7Var.c[i2].setAlpha(cn.V1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, sq7Var.e));
                    sq7Var.d[i2].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    sq7Var.d[i2].setVisibility(0);
                    TextView textView = sq7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(cn.V1(f2, f, sq7Var.e));
                    i2++;
                }
                break;
            case 9:
                q19 q19Var = (q19) obj;
                q19Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q19Var.e();
                break;
            case 10:
                ((m19) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                ula ulaVar = (ula) obj;
                ulaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ulaVar.invalidate();
                break;
            case 12:
                d2b d2bVar = (d2b) obj;
                d2bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2bVar.invalidate();
                break;
            case 13:
                q9b q9bVar = (q9b) obj;
                q9bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9bVar.L = true;
                q9bVar.invalidate();
                break;
            case 14:
                ((hbc) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                z5d z5dVar = (z5d) obj;
                View[] viewArr = z5dVar.e;
                if (z5dVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    z5dVar.c = abs;
                    p5d p5dVar = z5dVar.Q;
                    if (p5dVar != null) {
                        p5dVar.g(abs, z5dVar.d, z5dVar.b);
                    }
                }
                z5dVar.x(false);
                break;
            default:
                z6d z6dVar = (z6d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6dVar.N = floatValue;
                y6d y6dVar = z6dVar.m0;
                if (y6dVar != null) {
                    ((b7d) y6dVar).b.h0.d(z6dVar.T, floatValue);
                }
                z6dVar.invalidate();
                break;
        }
    }
}
