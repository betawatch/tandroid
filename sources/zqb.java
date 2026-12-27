// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zqb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zqb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                frb frbVar = (frb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                frbVar.H = floatValue;
                t1 t1Var = frbVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(an.V1(0.9f, 1.0f, frbVar.H));
                t1Var.setScaleY(an.V1(0.9f, 1.0f, frbVar.H));
                frbVar.b.invalidate();
                break;
            case 1:
                rrb rrbVar = (rrb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rrbVar.r = floatValue2;
                ege egeVar = rrbVar.y;
                if (egeVar != null) {
                    egeVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                rrbVar.a.invalidate();
                break;
            case 2:
                ((lsb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((nsb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                cxb cxbVar = (cxb) obj;
                cxbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cxbVar.a.invalidate();
                break;
            case 5:
                tod todVar = (tod) obj;
                todVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                todVar.C.invalidate();
                break;
            case 6:
                wqd wqdVar = (wqd) obj;
                wqdVar.getClass();
                wqdVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wqdVar.getTextView().setAlpha(wqdVar.I);
                wqdVar.requestLayout();
                wqdVar.invalidate();
                break;
            case 7:
                atd atdVar = (atd) obj;
                atdVar.getClass();
                atdVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                atdVar.C0.invalidate();
                atdVar.H0.invalidate();
                atdVar.W1.setAlpha(atdVar.t1);
                atdVar.V1.invalidate();
                atdVar.f1();
                break;
            case 8:
                atd atdVar2 = ((psd) obj).a;
                atdVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                atdVar2.C0.invalidate();
                atdVar2.H0.invalidate();
                atdVar2.W1.setAlpha(atdVar2.t1);
                atdVar2.V1.invalidate();
                atdVar2.f1();
                break;
            case 9:
                ctd ctdVar = (ctd) ((cs3) ((jb) obj).b).b;
                ctdVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ctdVar.invalidate();
                break;
            case 10:
                mtd mtdVar = (mtd) obj;
                mtdVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtdVar.invalidate();
                break;
            case 11:
                rzd rzdVar = (rzd) obj;
                rzdVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = rzdVar.a.getChildCount();
                while (r2 < childCount) {
                    int U = RecyclerView.U(rzdVar.a.getChildAt(r2));
                    int i = rzdVar.d.e;
                    if (U < i || i <= 0) {
                        rzdVar.a.getChildAt(r2).setAlpha(1.0f);
                    } else {
                        rzdVar.a.getChildAt(r2).setAlpha(rzdVar.I);
                    }
                    r2++;
                }
                break;
            case 12:
                l0e l0eVar = (l0e) obj;
                l0eVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0eVar.invalidate();
                break;
            case 13:
                h2e h2eVar = (h2e) obj;
                h2eVar.getClass();
                h2eVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                e2e e2eVar = (e2e) obj;
                e2eVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e2eVar.n0();
                break;
            case 15:
                ((f2e) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                z3e z3eVar = (z3e) obj;
                z3eVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z3eVar.m();
                break;
            case 17:
                ((a5e) obj).g(valueAnimator);
                break;
            case 18:
                m8e m8eVar = (m8e) obj;
                m8eVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m8eVar.invalidate();
                break;
            case 19:
                ((mae) obj).D0(valueAnimator);
                break;
            case 20:
                ade adeVar = (ade) obj;
                adeVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adeVar.f0 = valueAnimator.getAnimatedFraction();
                adeVar.invalidate();
                break;
            case 21:
                jfe jfeVar = (jfe) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jfeVar.b = floatValue3;
                jfeVar.setTranslationY(floatValue3);
                break;
            case 22:
                pne pneVar = (pne) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pneVar.setAnimationIdicatorProgress(floatValue4);
                one oneVar = pneVar.H;
                if (oneVar != null) {
                    oneVar.a(floatValue4);
                    break;
                }
                break;
            case 23:
                roe roeVar = (roe) obj;
                roeVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                roeVar.invalidate();
                break;
            case 24:
                jpe jpeVar = (jpe) obj;
                jpeVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpeVar.x();
                break;
            case 25:
                dqe dqeVar = (dqe) obj;
                dqeVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dqeVar.b.invalidate();
                break;
            case 26:
                qve qveVar = (qve) obj;
                qveVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qveVar.invalidate();
                break;
            case 27:
                zve zveVar = (zve) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zveVar.c.setRotationY(floatValue5);
                boolean z = floatValue5 > 90.0f;
                zveVar.d.setVisibility(z ? 4 : 0);
                zveVar.e.setVisibility(z ? 0 : 4);
                break;
            case 28:
                vwe vweVar = (vwe) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twe tweVar = vweVar.q;
                gxe gxeVar = vweVar.i;
                RectF rectF = vweVar.n;
                RectF rectF2 = vweVar.o;
                if (!vweVar.v) {
                    vweVar.e();
                    float interpolation = vweVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    s42 s42Var = vweVar.c;
                    if (s42Var != null) {
                        s42Var.V0(interpolation);
                    } else {
                        vweVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (vweVar.p != null && !rectF2.isEmpty()) {
                        ik2 W6 = vweVar.e.W6(vweVar.f);
                        ik2 ik2Var = vweVar.p;
                        if (W6 != ik2Var) {
                            ik2Var.H0.q(false);
                            vweVar.p = W6;
                        } else {
                            W6 = ik2Var;
                        }
                        if (W6 != null && !vweVar.s) {
                            W6.H0.q(true);
                            eue eueVar = vweVar.p.H0.m;
                            if (eueVar != null && eueVar.isAttachedToWindow()) {
                                rectF2.set(vweVar.c(eueVar));
                                vweVar.r = floatValue6;
                                float j = rw2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = uwb.B(j, 2.0f, 3.0f, j * j);
                                gxeVar.setAlpha((1.0f - B) * vweVar.l);
                                tweVar.setAlpha(B);
                                vweVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - an.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                vweVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    vweVar.j.g(centerX2, centerY);
                                }
                                vweVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                gxeVar.setAlpha(0.0f);
                                tweVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            gxeVar.setAlpha(0.0f);
                            tweVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                gxe gxeVar2 = (gxe) obj;
                gxeVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxeVar2.b();
                break;
        }
    }
}
