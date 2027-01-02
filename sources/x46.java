// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x46 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.s0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.f0 = floatValue < 0.5f ? (floatValue / 0.5f) * (-7.0f) : (1.0f - ((floatValue - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 1:
                da6 da6Var = (da6) obj;
                da6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                da6Var.invalidateSelf();
                break;
            case 2:
                y78 y78Var = (y78) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y78Var.c.setAlpha(floatValue2);
                y78Var.a.setAlpha(pm.V1(0.0f, 0.5f, floatValue2));
                y78Var.invalidate();
                break;
            case 3:
                ((ya6) obj).invalidate();
                break;
            case 4:
                ra6 ra6Var = (ra6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = ra6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (pm.V1(ra6Var.f, 1.0f, floatValue3) * 255.0f));
                    ra6Var.h.invalidate();
                    break;
                }
                break;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ra6 ra6Var2 = (ra6) ((xe4) obj).b;
                Drawable drawable2 = ra6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (pm.V1(1.0f, ra6Var2.f, floatValue4) * 255.0f));
                    ra6Var2.h.invalidate();
                    break;
                }
                break;
            case 6:
                ((qe6) obj).D0();
                break;
            case 7:
                ((te8) obj).O.i0.invalidate();
                break;
            case 8:
                q77 q77Var = (q77) obj;
                q77Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q77Var.invalidate();
                break;
            case 9:
                ((ok7) obj).invalidate();
                break;
            case 10:
                sr7 sr7Var = (sr7) obj;
                sr7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                sr7Var.invalidate();
                break;
            case 11:
                oy7 oy7Var = (oy7) obj;
                oy7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oy7Var.invalidate();
                break;
            case 12:
                cz7 cz7Var = (cz7) obj;
                cz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cz7Var.invalidate();
                break;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * pm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                break;
            case 14:
                q28 q28Var = ((j28) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q28Var.e0 = floatValue6;
                q28Var.h(floatValue6);
                break;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((c98) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-pm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue7 * pm.M(4.0f));
                break;
            case 16:
                ((qa8) obj).c();
                break;
            case 17:
                PhotoViewer photoViewer = ((we8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                break;
            case 18:
                PhotoViewer photoViewer2 = ((we8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                break;
            case 19:
                ((PhotoViewer) ((ye8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 20:
                PhotoViewer photoViewer3 = ((s) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                break;
            case 21:
                ((lf8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                sg8 sg8Var = (sg8) obj;
                sg8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg8Var.f();
                break;
            case 23:
                dh8 dh8Var = (dh8) obj;
                dh8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh8Var.invalidate();
                break;
            case 24:
                vl2 vl2Var = (vl2) obj;
                vl2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl2Var.invalidate();
                break;
            case 25:
                xm8 xm8Var = (xm8) obj;
                xm8Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xm8Var.n.invalidate();
                vm8 vm8Var = xm8Var.r;
                if (vm8Var != null) {
                    vm8Var.invalidate();
                    break;
                }
                break;
            case 26:
                no8 no8Var = (no8) obj;
                no8Var.getClass();
                no8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no8Var.e();
                break;
            case 27:
                mo8 mo8Var = (mo8) obj;
                mo8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo8Var.invalidate();
                break;
            case 28:
                gtf gtfVar = (gtf) obj;
                gtfVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (pm.q.x - pm.M(36.0f)) - pm.M(52.0f);
                dq8 dq8Var = gtfVar.c;
                dq8Var.getLayoutParams().width = pm.M(52.0f) + ((int) (M * gtfVar.I));
                dq8Var.requestLayout();
                break;
            default:
                ProfileActivity profileActivity = ((as8) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                break;
        }
    }
}
