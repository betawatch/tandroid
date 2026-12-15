// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yjb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((akb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                nob nobVar = (nob) obj;
                nobVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nobVar.a.invalidate();
                break;
            case 2:
                vwb vwbVar = (vwb) obj;
                vwbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.C.invalidate();
                break;
            case 3:
                xyb xybVar = (xyb) obj;
                xybVar.getClass();
                xybVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xybVar.getTextView().setAlpha(xybVar.F);
                xybVar.requestLayout();
                xybVar.invalidate();
                break;
            case 4:
                a1c a1cVar = (a1c) obj;
                a1cVar.getClass();
                a1cVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1cVar.z0.invalidate();
                a1cVar.E0.invalidate();
                a1cVar.T1.setAlpha(a1cVar.q1);
                a1cVar.S1.invalidate();
                a1cVar.Y0();
                break;
            case 5:
                a1c a1cVar2 = ((p0c) obj).a;
                a1cVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1cVar2.z0.invalidate();
                a1cVar2.E0.invalidate();
                a1cVar2.T1.setAlpha(a1cVar2.q1);
                a1cVar2.S1.invalidate();
                a1cVar2.Y0();
                break;
            case 6:
                c1c c1cVar = (c1c) ((qo3) ((jb) obj).b).b;
                c1cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c1cVar.invalidate();
                break;
            case 7:
                l1c l1cVar = (l1c) obj;
                l1cVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l1cVar.invalidate();
                break;
            case 8:
                n7c n7cVar = (n7c) obj;
                n7cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = n7cVar.a.getChildCount();
                while (r3 < childCount) {
                    int T = RecyclerView.T(n7cVar.a.getChildAt(r3));
                    int i = n7cVar.d.e;
                    if (T < i || i <= 0) {
                        n7cVar.a.getChildAt(r3).setAlpha(1.0f);
                    } else {
                        n7cVar.a.getChildAt(r3).setAlpha(n7cVar.F);
                    }
                    r3++;
                }
                break;
            case 9:
                h8c h8cVar = (h8c) obj;
                h8cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h8cVar.invalidate();
                break;
            case 10:
                dac dacVar = (dac) obj;
                dacVar.getClass();
                dacVar.X0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                aac aacVar = (aac) obj;
                aacVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aacVar.n0();
                break;
            case 12:
                ((bac) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                vbc vbcVar = (vbc) obj;
                vbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vbcVar.m();
                break;
            case 14:
                ((vcc) obj).g(valueAnimator);
                break;
            case 15:
                zfc zfcVar = (zfc) obj;
                zfcVar.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zfcVar.invalidate();
                break;
            case 16:
                ((xhc) obj).w0(valueAnimator);
                break;
            case 17:
                ikc ikcVar = (ikc) obj;
                ikcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ikcVar.c0 = valueAnimator.getAnimatedFraction();
                ikcVar.invalidate();
                break;
            case 18:
                gmc gmcVar = (gmc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmcVar.b = floatValue;
                gmcVar.setTranslationY(floatValue);
                break;
            case 19:
                gtc gtcVar = (gtc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gtcVar.setAnimationIdicatorProgress(floatValue2);
                ftc ftcVar = gtcVar.E;
                if (ftcVar != null) {
                    ftcVar.a(floatValue2);
                    break;
                }
                break;
            case 20:
                iuc iucVar = (iuc) obj;
                iucVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iucVar.invalidate();
                break;
            case 21:
                avc avcVar = (avc) obj;
                avcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                avcVar.x();
                break;
            case 22:
                rvc rvcVar = (rvc) obj;
                rvcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rvcVar.b.invalidate();
                break;
            case 23:
                c1d c1dVar = (c1d) obj;
                c1dVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c1dVar.invalidate();
                break;
            case 24:
                k1d k1dVar = (k1d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k1dVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                k1dVar.d.setVisibility(z ? 4 : 0);
                k1dVar.e.setVisibility(z ? 0 : 4);
                break;
            case 25:
                g2d g2dVar = (g2d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e2d e2dVar = g2dVar.q;
                t2d t2dVar = g2dVar.i;
                RectF rectF = g2dVar.n;
                RectF rectF2 = g2dVar.o;
                if (!g2dVar.v) {
                    g2dVar.e();
                    float interpolation = g2dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    b32 b32Var = g2dVar.c;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        g2dVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (g2dVar.p != null && !rectF2.isEmpty()) {
                        li2 L6 = g2dVar.e.L6(g2dVar.f);
                        li2 li2Var = g2dVar.p;
                        if (L6 != li2Var) {
                            li2Var.E0.q(false);
                            g2dVar.p = L6;
                        } else {
                            L6 = li2Var;
                        }
                        if (L6 != null && !g2dVar.s) {
                            L6.E0.q(true);
                            pzc pzcVar = g2dVar.p.E0.m;
                            if (pzcVar != null && pzcVar.isAttachedToWindow()) {
                                rectF2.set(g2dVar.c(pzcVar));
                                g2dVar.r = floatValue4;
                                float g = zu2.g(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float z2 = n4c.z(g, 2.0f, 3.0f, g * g);
                                t2dVar.setAlpha((1.0f - z2) * g2dVar.l);
                                e2dVar.setAlpha(z2);
                                g2dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                g2dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    g2dVar.j.g(centerX2, centerY);
                                }
                                g2dVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                t2dVar.setAlpha(0.0f);
                                e2dVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            t2dVar.setAlpha(0.0f);
                            e2dVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 26:
                t2d t2dVar2 = (t2d) obj;
                t2dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t2dVar2.b();
                break;
            case 27:
                ((f3d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                e4d e4dVar = (e4d) obj;
                e4dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e4dVar.invalidate();
                break;
            default:
                g4d g4dVar = (g4d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                g4dVar.w = f5.floatValue();
                g4dVar.f.a(f5);
                View view = g4dVar.a;
                view.setAlpha(1.0f - g4d.c(0.05f, 0.45f, g4dVar.w));
                view.setScaleX(1.0f - (g4dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = g4dVar.b;
                editTextBoldCursor.setAlpha(g4d.c(0.3f, 0.9f, g4dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - g4dVar.w) * o40.d(80.0f, g4dVar.getWidth(), 0));
                g4dVar.invalidate();
                break;
        }
    }
}
