// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc4(uz5 uz5Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = uz5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ed4 ed4Var = (ed4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ed4Var.getChildCount()) {
                    ed4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 1:
                ed4 ed4Var2 = (ed4) ((xc4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ed4Var2.getChildCount()) {
                    ed4Var2.getChildAt(i).setAlpha(min);
                    ed4Var2.getChildAt(i).setTranslationY((1.0f - ed4Var2.I) * am.M(6.0f));
                    i++;
                }
                ed4Var2.requestLayout();
                break;
            case 2:
                zc4 zc4Var = (zc4) obj;
                zc4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zc4Var.b();
                zc4Var.invalidate();
                break;
            case 3:
                si4 si4Var = (si4) obj;
                si4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                si4Var.invalidate();
                break;
            case 4:
                ((rj4) obj).f(valueAnimator);
                break;
            case 5:
                rj4 rj4Var = ((jj4) obj).F;
                rj4Var.G.invalidate();
                rj4Var.invalidate();
                break;
            case 6:
                pk4 pk4Var = (pk4) obj;
                pk4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = pk4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = pk4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 7:
                yn4 yn4Var = (yn4) obj;
                yn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn4Var.i();
                break;
            case 8:
                zn4 zn4Var = (zn4) obj;
                zn4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn4Var.invalidate();
                break;
            case 9:
                ((ep4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 10:
                ((sx4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                yz4 yz4Var = (yz4) obj;
                yz4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz4Var.invalidate();
                break;
            case 12:
                n05 n05Var = (n05) obj;
                n05Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n05Var.invalidateSelf();
                break;
            case 13:
                b15 b15Var = (b15) obj;
                b15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b15Var.invalidate();
                wk4 wk4Var = b15Var.x;
                if (wk4Var != null) {
                    wk4Var.run();
                    break;
                }
                break;
            case 14:
                xe5 xe5Var = (xe5) obj;
                xe5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5Var.E1(true);
                xe5Var.k1.invalidate();
                xe5Var.F1.invalidate();
                break;
            case 15:
                ke5 ke5Var = (ke5) obj;
                ke5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ke5Var.a.invalidate();
                break;
            case 16:
                ne5 ne5Var = (ne5) obj;
                ne5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5 xe5Var2 = ne5Var.L;
                xe5Var2.F1.invalidate();
                xe5Var2.P3.invalidate();
                xe5Var2.b.invalidate();
                xe5Var2.A1();
                break;
            case 17:
                fg5 fg5Var = (fg5) obj;
                dg5 dg5Var = fg5Var.a;
                if (!fg5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    fg5Var.d0 = floatValue4;
                    fg5Var.W.setPinnedProgress(floatValue4);
                    dg5Var.setScaleX(1.0f - (fg5Var.d0 * 0.6f));
                    dg5Var.setScaleY(1.0f - (fg5Var.d0 * 0.6f));
                    if (fg5Var.Y) {
                        fg5Var.j();
                        break;
                    }
                }
                break;
            case 18:
                mg5 mg5Var = (mg5) obj;
                mg5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg5Var.d();
                break;
            case 19:
                mi5 mi5Var = (mi5) obj;
                lf0 lf0Var = mi5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = mi5Var.I ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                lf0Var.setScaleX(f4);
                lf0Var.setScaleY(f4);
                if (!mi5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                mi5Var.J = floatValue5;
                mi5Var.invalidate();
                break;
            case 20:
                xl5 xl5Var = (xl5) obj;
                xl5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xl5Var.invalidate();
                break;
            case 21:
                mt5 mt5Var = (mt5) obj;
                mt5Var.getClass();
                mt5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                yy5 yy5Var = (yy5) obj;
                yy5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yy5Var.b.invalidate();
                break;
            case 23:
                yy5 yy5Var2 = ((xy5) obj).e;
                yy5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yy5Var2.b.invalidate();
                break;
            case 24:
                ((qz5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                uz5 uz5Var = (uz5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qz5 qz5Var = uz5Var.E;
                if (qz5Var != null) {
                    qz5Var.setProgress(floatValue6);
                }
                uz5Var.y(floatValue6);
                break;
            case 26:
                b26 b26Var = (b26) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b26Var.s = floatValue7;
                b26Var.d(floatValue7);
                break;
            case 27:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue8 < 0.5f ? (floatValue8 / 0.5f) * (-7.0f) : (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 28:
                ne6 ne6Var = (ne6) obj;
                ne6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne6Var.invalidateSelf();
                break;
            default:
                nc8 nc8Var = (nc8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nc8Var.c.setAlpha(floatValue9);
                nc8Var.a.setAlpha(am.U1(0.0f, 0.5f, floatValue9));
                nc8Var.invalidate();
                break;
        }
    }

    public /* synthetic */ wc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
