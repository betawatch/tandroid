// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yk6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk8 mk8Var = (mk8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mk8Var.c.setAlpha(floatValue);
                mk8Var.a.setAlpha(cm.U1(0.0f, 0.5f, floatValue));
                mk8Var.invalidate();
                break;
            case 1:
                ((ol6) obj).invalidate();
                break;
            case 2:
                hl6 hl6Var = (hl6) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = hl6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (cm.U1(hl6Var.f, 1.0f, floatValue2) * 255.0f));
                    hl6Var.h.invalidate();
                    break;
                }
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl6 hl6Var2 = (hl6) ((g15) obj).b;
                Drawable drawable2 = hl6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (cm.U1(1.0f, hl6Var2.f, floatValue3) * 255.0f));
                    hl6Var2.h.invalidate();
                    break;
                }
                break;
            case 4:
                ((vo6) obj).D0();
                break;
            case 5:
                ((rr8) obj).O.i0.invalidate();
                break;
            case 6:
                gj7 gj7Var = (gj7) obj;
                gj7Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj7Var.invalidate();
                break;
            case 7:
                ((aw7) obj).invalidate();
                break;
            case 8:
                d38 d38Var = (d38) obj;
                d38Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                d38Var.invalidate();
                break;
            case 9:
                da8 da8Var = (da8) obj;
                da8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                da8Var.invalidate();
                break;
            case 10:
                ta8 ta8Var = (ta8) obj;
                ta8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ta8Var.invalidate();
                break;
            case 11:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue4);
                passcodeActivity.w.setTranslationY((1.0f - floatValue4) * cm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                break;
            case 12:
                me8 me8Var = ((fe8) obj).d;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me8Var.e0 = floatValue5;
                me8Var.h(floatValue5);
                break;
            case 13:
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ul8) obj).c;
                textViewArr[0].setAlpha(floatValue6);
                float f = 1.0f - floatValue6;
                textViewArr[0].setTranslationY((-cm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue6 * cm.M(4.0f));
                break;
            case 14:
                ((mn8) obj).c();
                break;
            case 15:
                PhotoViewer photoViewer = ((ur8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                break;
            case 16:
                PhotoViewer photoViewer2 = ((ur8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                break;
            case 17:
                ((PhotoViewer) ((wr8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 18:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                break;
            case 19:
                ((ks8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                qt8 qt8Var = (qt8) obj;
                qt8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qt8Var.f();
                break;
            case 21:
                bu8 bu8Var = (bu8) obj;
                bu8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bu8Var.invalidate();
                break;
            case 22:
                yp2 yp2Var = (yp2) obj;
                yp2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yp2Var.invalidate();
                break;
            case 23:
                d09 d09Var = (d09) obj;
                d09Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d09Var.n.invalidate();
                b09 b09Var = d09Var.r;
                if (b09Var != null) {
                    b09Var.invalidate();
                    break;
                }
                break;
            case 24:
                a29 a29Var = (a29) obj;
                a29Var.getClass();
                a29Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a29Var.e();
                break;
            case 25:
                z19 z19Var = (z19) obj;
                z19Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z19Var.invalidate();
                break;
            case 26:
                c5d c5dVar = (c5d) obj;
                c5dVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (cm.q.x - cm.M(36.0f)) - cm.M(52.0f);
                u39 u39Var = c5dVar.c;
                u39Var.getLayoutParams().width = cm.M(52.0f) + ((int) (M * c5dVar.I));
                u39Var.requestLayout();
                break;
            case 27:
                ProfileActivity profileActivity = ((s59) obj).n2;
                RectF rectF = ProfileActivity.v7;
                profileActivity.b4();
                break;
            case 28:
                ((v59) obj).G.a.invalidate();
                break;
            default:
                u79 u79Var = (u79) obj;
                float[] fArr = u79Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                u79Var.J = animatedFraction;
                u79Var.e(true, cm.V1(animatedFraction, fArr));
                break;
        }
    }
}
