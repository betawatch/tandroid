// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yh4(dy5 dy5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = dy5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi4 bi4Var = (bi4) obj;
                bi4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bi4Var.invalidate();
                break;
            case 1:
                ((aj4) obj).f(valueAnimator);
                break;
            case 2:
                aj4 aj4Var = ((si4) obj).F;
                aj4Var.G.invalidate();
                aj4Var.invalidate();
                break;
            case 3:
                zj4 zj4Var = (zj4) obj;
                zj4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = zj4Var.c;
                imageView.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = zj4Var.f;
                float f2 = 1.0f - floatValue;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 4:
                kn4 kn4Var = (kn4) obj;
                kn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kn4Var.i();
                break;
            case 5:
                ln4 ln4Var = (ln4) obj;
                ln4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln4Var.invalidate();
                break;
            case 6:
                ((ro4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                ((cx4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                fd5 fd5Var = (fd5) obj;
                fd5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd5Var.E1(true);
                fd5Var.k1.invalidate();
                fd5Var.F1.invalidate();
                break;
            case 9:
                rc5 rc5Var = (rc5) obj;
                rc5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rc5Var.a.invalidate();
                break;
            case 10:
                vc5 vc5Var = (vc5) obj;
                vc5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd5 fd5Var2 = vc5Var.L;
                fd5Var2.F1.invalidate();
                fd5Var2.P3.invalidate();
                fd5Var2.b.invalidate();
                fd5Var2.A1();
                break;
            case 11:
                ne5 ne5Var = (ne5) obj;
                le5 le5Var = ne5Var.a;
                if (!ne5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ne5Var.d0 = floatValue2;
                    ne5Var.W.setPinnedProgress(floatValue2);
                    le5Var.setScaleX(1.0f - (ne5Var.d0 * 0.6f));
                    le5Var.setScaleY(1.0f - (ne5Var.d0 * 0.6f));
                    if (ne5Var.Y) {
                        ne5Var.j();
                        break;
                    }
                }
                break;
            case 12:
                ve5 ve5Var = (ve5) obj;
                ve5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ve5Var.d();
                break;
            case 13:
                wg5 wg5Var = (wg5) obj;
                bf0 bf0Var = wg5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = wg5Var.I ? 1.0f - (0.18f * floatValue3) : 0.82f + (0.18f * floatValue3);
                bf0Var.setScaleX(f4);
                bf0Var.setScaleY(f4);
                if (!wg5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                wg5Var.J = floatValue3;
                wg5Var.invalidate();
                break;
            case 14:
                gk5 gk5Var = (gk5) obj;
                gk5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                gk5Var.invalidate();
                break;
            case 15:
                vr5 vr5Var = (vr5) obj;
                vr5Var.getClass();
                vr5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 16:
                ix5 ix5Var = (ix5) obj;
                ix5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ix5Var.b.invalidate();
                break;
            case 17:
                ix5 ix5Var2 = ((hx5) obj).e;
                ix5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ix5Var2.b.invalidate();
                break;
            case 18:
                dy5 dy5Var = (dy5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zx5 zx5Var = dy5Var.C;
                if (zx5Var != null) {
                    zx5Var.setProgress(floatValue4);
                }
                dy5Var.y(floatValue4);
                break;
            case 19:
                ((zx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                l06 l06Var = (l06) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l06Var.s = floatValue5;
                l06Var.d(floatValue5);
                break;
            case 21:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.p0;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue6 < 0.5f ? (floatValue6 / 0.5f) * (-7.0f) : (1.0f - ((floatValue6 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 22:
                vc6 vc6Var = (vc6) obj;
                vc6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vc6Var.invalidateSelf();
                break;
            case 23:
                ba8 ba8Var = (ba8) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ba8Var.c.setAlpha(floatValue7);
                ba8Var.a.setAlpha(pl.T1(0.0f, 0.5f, floatValue7));
                ba8Var.invalidate();
                break;
            case 24:
                ((qd6) obj).invalidate();
                break;
            case 25:
                jd6 jd6Var = (jd6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = jd6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (pl.T1(jd6Var.f, 1.0f, floatValue8) * 255.0f));
                    jd6Var.h.invalidate();
                    break;
                }
                break;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jd6 jd6Var2 = (jd6) ((be5) obj).b;
                Drawable drawable2 = jd6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (pl.T1(1.0f, jd6Var2.f, floatValue9) * 255.0f));
                    jd6Var2.h.invalidate();
                    break;
                }
                break;
            case 27:
                ((wg6) obj).v0();
                break;
            case 28:
                ((jh8) obj).L.f0.invalidate();
                break;
            default:
                ((on7) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ yh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
