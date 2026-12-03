// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xh4(by5 by5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = by5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ai4 ai4Var = (ai4) obj;
                ai4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ai4Var.invalidate();
                break;
            case 1:
                ((zi4) obj).f(valueAnimator);
                break;
            case 2:
                zi4 zi4Var = ((ri4) obj).F;
                zi4Var.G.invalidate();
                zi4Var.invalidate();
                break;
            case 3:
                yj4 yj4Var = (yj4) obj;
                yj4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = yj4Var.c;
                imageView.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = yj4Var.f;
                float f2 = 1.0f - floatValue;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 4:
                in4 in4Var = (in4) obj;
                in4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                in4Var.i();
                break;
            case 5:
                jn4 jn4Var = (jn4) obj;
                jn4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn4Var.invalidate();
                break;
            case 6:
                ((po4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                ((ax4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                dd5 dd5Var = (dd5) obj;
                dd5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dd5Var.E1(true);
                dd5Var.k1.invalidate();
                dd5Var.F1.invalidate();
                break;
            case 9:
                pc5 pc5Var = (pc5) obj;
                pc5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pc5Var.a.invalidate();
                break;
            case 10:
                tc5 tc5Var = (tc5) obj;
                tc5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dd5 dd5Var2 = tc5Var.L;
                dd5Var2.F1.invalidate();
                dd5Var2.P3.invalidate();
                dd5Var2.b.invalidate();
                dd5Var2.A1();
                break;
            case 11:
                le5 le5Var = (le5) obj;
                je5 je5Var = le5Var.a;
                if (!le5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    le5Var.d0 = floatValue2;
                    le5Var.W.setPinnedProgress(floatValue2);
                    je5Var.setScaleX(1.0f - (le5Var.d0 * 0.6f));
                    je5Var.setScaleY(1.0f - (le5Var.d0 * 0.6f));
                    if (le5Var.Y) {
                        le5Var.j();
                        break;
                    }
                }
                break;
            case 12:
                te5 te5Var = (te5) obj;
                te5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                te5Var.d();
                break;
            case 13:
                ug5 ug5Var = (ug5) obj;
                af0 af0Var = ug5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = ug5Var.I ? 1.0f - (0.18f * floatValue3) : 0.82f + (0.18f * floatValue3);
                af0Var.setScaleX(f4);
                af0Var.setScaleY(f4);
                if (!ug5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                ug5Var.J = floatValue3;
                ug5Var.invalidate();
                break;
            case 14:
                ek5 ek5Var = (ek5) obj;
                ek5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ek5Var.invalidate();
                break;
            case 15:
                tr5 tr5Var = (tr5) obj;
                tr5Var.getClass();
                tr5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 16:
                gx5 gx5Var = (gx5) obj;
                gx5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gx5Var.b.invalidate();
                break;
            case 17:
                gx5 gx5Var2 = ((fx5) obj).e;
                gx5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gx5Var2.b.invalidate();
                break;
            case 18:
                by5 by5Var = (by5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xx5 xx5Var = by5Var.C;
                if (xx5Var != null) {
                    xx5Var.setProgress(floatValue4);
                }
                by5Var.y(floatValue4);
                break;
            case 19:
                ((xx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                j06 j06Var = (j06) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j06Var.s = floatValue5;
                j06Var.d(floatValue5);
                break;
            case 21:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.p0;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue6 < 0.5f ? (floatValue6 / 0.5f) * (-7.0f) : (1.0f - ((floatValue6 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 22:
                tc6 tc6Var = (tc6) obj;
                tc6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc6Var.invalidateSelf();
                break;
            case 23:
                aa8 aa8Var = (aa8) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aa8Var.c.setAlpha(floatValue7);
                aa8Var.a.setAlpha(ol.S1(0.0f, 0.5f, floatValue7));
                aa8Var.invalidate();
                break;
            case 24:
                ((od6) obj).invalidate();
                break;
            case 25:
                hd6 hd6Var = (hd6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = hd6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (ol.S1(hd6Var.f, 1.0f, floatValue8) * 255.0f));
                    hd6Var.h.invalidate();
                    break;
                }
                break;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hd6 hd6Var2 = (hd6) ((zd5) obj).b;
                Drawable drawable2 = hd6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (ol.S1(1.0f, hd6Var2.f, floatValue9) * 255.0f));
                    hd6Var2.h.invalidate();
                    break;
                }
                break;
            case 27:
                ((ug6) obj).v0();
                break;
            case 28:
                ((ih8) obj).L.f0.invalidate();
                break;
            default:
                ((nn7) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ xh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
