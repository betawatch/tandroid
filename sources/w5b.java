// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w5b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                b6b b6bVar = (b6b) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6bVar.H = floatValue;
                t1 t1Var = b6bVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(pm.V1(0.9f, 1.0f, b6bVar.H));
                t1Var.setScaleY(pm.V1(0.9f, 1.0f, b6bVar.H));
                b6bVar.b.invalidate();
                break;
            case 1:
                n6b n6bVar = (n6b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n6bVar.r = floatValue2;
                xjf xjfVar = n6bVar.y;
                if (xjfVar != null) {
                    xjfVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                n6bVar.a.invalidate();
                break;
            case 2:
                ((e7b) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((g7b) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                bcb bcbVar = (bcb) obj;
                bcbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bcbVar.a.invalidate();
                break;
            case 5:
                qte qteVar = (qte) obj;
                qteVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qteVar.C.invalidate();
                break;
            case 6:
                uve uveVar = (uve) obj;
                uveVar.getClass();
                uveVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uveVar.getTextView().setAlpha(uveVar.I);
                uveVar.requestLayout();
                uveVar.invalidate();
                break;
            case 7:
                oxe oxeVar = (oxe) obj;
                oxeVar.getClass();
                oxeVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxeVar.C0.invalidate();
                oxeVar.H0.invalidate();
                oxeVar.W1.setAlpha(oxeVar.t1);
                oxeVar.V1.invalidate();
                oxeVar.f1();
                break;
            case 8:
                oxe oxeVar2 = (oxe) ((yk8) obj).b;
                oxeVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxeVar2.C0.invalidate();
                oxeVar2.H0.invalidate();
                oxeVar2.W1.setAlpha(oxeVar2.t1);
                oxeVar2.V1.invalidate();
                oxeVar2.f1();
                break;
            case 9:
                qxe qxeVar = (qxe) ((fm3) ((jb) obj).b).b;
                qxeVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxeVar.invalidate();
                break;
            case 10:
                zxe zxeVar = (zxe) obj;
                zxeVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zxeVar.invalidate();
                break;
            case 11:
                e4f e4fVar = (e4f) obj;
                e4fVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = e4fVar.a.getChildCount();
                while (r2 < childCount) {
                    int U = RecyclerView.U(e4fVar.a.getChildAt(r2));
                    int i = e4fVar.d.e;
                    if (U < i || i <= 0) {
                        e4fVar.a.getChildAt(r2).setAlpha(1.0f);
                    } else {
                        e4fVar.a.getChildAt(r2).setAlpha(e4fVar.I);
                    }
                    r2++;
                }
                break;
            case 12:
                z4f z4fVar = (z4f) obj;
                z4fVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4fVar.invalidate();
                break;
            case 13:
                n6f n6fVar = (n6f) obj;
                n6fVar.getClass();
                n6fVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                l6f l6fVar = (l6f) obj;
                l6fVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6fVar.m0();
                break;
            case 15:
                ((e6f) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                c8f c8fVar = (c8f) obj;
                c8fVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8fVar.m();
                break;
            case 17:
                ((c9f) obj).g(valueAnimator);
                break;
            case 18:
                vcf vcfVar = (vcf) obj;
                vcfVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vcfVar.invalidate();
                break;
            case 19:
                ((mef) obj).D0(valueAnimator);
                break;
            case 20:
                xgf xgfVar = (xgf) obj;
                xgfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgfVar.f0 = valueAnimator.getAnimatedFraction();
                xgfVar.invalidate();
                break;
            case 21:
                cjf cjfVar = (cjf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cjfVar.b = floatValue3;
                cjfVar.setTranslationY(floatValue3);
                break;
            case 22:
                rrf rrfVar = (rrf) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rrfVar.setAnimationIdicatorProgress(floatValue4);
                qrf qrfVar = rrfVar.H;
                if (qrfVar != null) {
                    qrfVar.e(floatValue4);
                    break;
                }
                break;
            case 23:
                usf usfVar = (usf) obj;
                usfVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                usfVar.invalidate();
                break;
            case 24:
                ktf ktfVar = (ktf) obj;
                ktfVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ktfVar.x();
                break;
            case 25:
                buf bufVar = (buf) obj;
                bufVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bufVar.b.invalidate();
                break;
            case 26:
                hzf hzfVar = (hzf) obj;
                hzfVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hzfVar.invalidate();
                break;
            case 27:
                qzf qzfVar = (qzf) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qzfVar.c.setRotationY(floatValue5);
                boolean z = floatValue5 > 90.0f;
                qzfVar.d.setVisibility(z ? 4 : 0);
                qzfVar.e.setVisibility(z ? 0 : 4);
                break;
            case 28:
                m0g m0gVar = (m0g) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k0g k0gVar = m0gVar.q;
                x0g x0gVar = m0gVar.i;
                RectF rectF = m0gVar.n;
                RectF rectF2 = m0gVar.o;
                if (!m0gVar.v) {
                    m0gVar.e();
                    float interpolation = m0gVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    f12 f12Var = m0gVar.c;
                    if (f12Var != null) {
                        f12Var.V0(interpolation);
                    } else {
                        m0gVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (m0gVar.p != null && !rectF2.isEmpty()) {
                        pf2 W6 = m0gVar.e.W6(m0gVar.f);
                        pf2 pf2Var = m0gVar.p;
                        if (W6 != pf2Var) {
                            pf2Var.H0.q(false);
                            m0gVar.p = W6;
                        } else {
                            W6 = pf2Var;
                        }
                        if (W6 != null && !m0gVar.s) {
                            W6.H0.q(true);
                            ayf ayfVar = m0gVar.p.H0.m;
                            if (ayfVar != null && ayfVar.isAttachedToWindow()) {
                                rectF2.set(m0gVar.c(ayfVar));
                                m0gVar.r = floatValue6;
                                float j = sr2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float A = dja.A(j, 2.0f, 3.0f, j * j);
                                x0gVar.setAlpha((1.0f - A) * m0gVar.l);
                                k0gVar.setAlpha(A);
                                m0gVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - pm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                m0gVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    m0gVar.j.g(centerX2, centerY);
                                }
                                m0gVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                x0gVar.setAlpha(0.0f);
                                k0gVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            x0gVar.setAlpha(0.0f);
                            k0gVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                x0g x0gVar2 = (x0g) obj;
                x0gVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x0gVar2.b();
                break;
        }
    }
}
