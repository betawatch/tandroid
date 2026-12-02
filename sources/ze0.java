// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ze0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze0(Object obj, byte b) {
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
                ((jc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                ds0 ds0Var = (ds0) obj;
                ds0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds0Var.f.invalidate();
                break;
            case 2:
                bw1 bw1Var = (bw1) obj;
                bw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.m1.invalidate();
                break;
            case 3:
                an2 an2Var = (an2) obj;
                an2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an2Var.p.invalidate();
                break;
            case 4:
                rl3 rl3Var = (rl3) obj;
                rl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = rl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                ur3 ur3Var = (ur3) obj;
                ur3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ur3Var.I = true;
                ur3Var.invalidate();
                break;
            case 6:
                s1a s1aVar = ((gx5) obj).e.j1;
                int i = s1aVar.D1;
                if (i != -1 && (view = s1aVar.E1) != null) {
                    s1aVar.s1(i, view);
                    s1aVar.invalidate();
                    break;
                }
                break;
            case 7:
                ((ey5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.o0();
                break;
            case 9:
                ch7 ch7Var = (ch7) obj;
                ch7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ch7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    ch7Var.c[i2].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    ch7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    ch7Var.c[i2].setAlpha(ol.S1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, ch7Var.e));
                    ch7Var.d[i2].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    ch7Var.d[i2].setVisibility(0);
                    TextView textView = ch7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(ol.S1(f2, f, ch7Var.e));
                    i2++;
                }
                break;
            case 10:
                up8 up8Var = (up8) obj;
                up8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.e();
                break;
            case 11:
                ((rp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                s8a s8aVar = (s8a) obj;
                s8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8aVar.invalidate();
                break;
            case 13:
                yoa yoaVar = (yoa) obj;
                yoaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yoaVar.invalidate();
                break;
            case 14:
                xva xvaVar = (xva) obj;
                xvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xvaVar.I = true;
                xvaVar.invalidate();
                break;
            case 15:
                ((nwb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                woc wocVar = (woc) obj;
                View[] viewArr = wocVar.e;
                if (wocVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    wocVar.c = abs;
                    moc mocVar = wocVar.N;
                    if (mocVar != null) {
                        mocVar.f(abs, wocVar.d, wocVar.b);
                    }
                }
                wocVar.w(false);
                break;
            default:
                xpc xpcVar = (xpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpcVar.K = floatValue;
                wpc wpcVar = xpcVar.j0;
                if (wpcVar != null) {
                    ((zpc) wpcVar).b.e0.d(xpcVar.Q, floatValue);
                }
                xpcVar.invalidate();
                break;
        }
    }
}
