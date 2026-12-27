// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yrb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yrb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                esb esbVar = (esb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                esbVar.H = floatValue;
                t1 t1Var = esbVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(an.V1(0.9f, 1.0f, esbVar.H));
                t1Var.setScaleY(an.V1(0.9f, 1.0f, esbVar.H));
                esbVar.b.invalidate();
                break;
            case 1:
                qsb qsbVar = (qsb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsbVar.r = floatValue2;
                qhe qheVar = qsbVar.y;
                if (qheVar != null) {
                    qheVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                qsbVar.a.invalidate();
                break;
            case 2:
                ((ktb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((mtb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                iyb iybVar = (iyb) obj;
                iybVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iybVar.a.invalidate();
                break;
            case 5:
                cqd cqdVar = (cqd) obj;
                cqdVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cqdVar.C.invalidate();
                break;
            case 6:
                fsd fsdVar = (fsd) obj;
                fsdVar.getClass();
                fsdVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fsdVar.getTextView().setAlpha(fsdVar.I);
                fsdVar.requestLayout();
                fsdVar.invalidate();
                break;
            case 7:
                jud judVar = (jud) obj;
                judVar.getClass();
                judVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                judVar.C0.invalidate();
                judVar.H0.invalidate();
                judVar.W1.setAlpha(judVar.t1);
                judVar.V1.invalidate();
                judVar.f1();
                break;
            case 8:
                jud judVar2 = ((ytd) obj).a;
                judVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                judVar2.C0.invalidate();
                judVar2.H0.invalidate();
                judVar2.W1.setAlpha(judVar2.t1);
                judVar2.V1.invalidate();
                judVar2.f1();
                break;
            case 9:
                lud ludVar = (lud) ((ds3) ((jb) obj).b).b;
                ludVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ludVar.invalidate();
                break;
            case 10:
                wud wudVar = (wud) obj;
                wudVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wudVar.invalidate();
                break;
            case 11:
                d1e d1eVar = (d1e) obj;
                d1eVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = d1eVar.a.getChildCount();
                while (r2 < childCount) {
                    int U = RecyclerView.U(d1eVar.a.getChildAt(r2));
                    int i = d1eVar.d.e;
                    if (U < i || i <= 0) {
                        d1eVar.a.getChildAt(r2).setAlpha(1.0f);
                    } else {
                        d1eVar.a.getChildAt(r2).setAlpha(d1eVar.I);
                    }
                    r2++;
                }
                break;
            case 12:
                y1e y1eVar = (y1e) obj;
                y1eVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y1eVar.invalidate();
                break;
            case 13:
                u3e u3eVar = (u3e) obj;
                u3eVar.getClass();
                u3eVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                r3e r3eVar = (r3e) obj;
                r3eVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r3eVar.n0();
                break;
            case 15:
                ((s3e) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                m5e m5eVar = (m5e) obj;
                m5eVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m5eVar.m();
                break;
            case 17:
                ((m6e) obj).g(valueAnimator);
                break;
            case 18:
                y9e y9eVar = (y9e) obj;
                y9eVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9eVar.invalidate();
                break;
            case 19:
                ((ybe) obj).D0(valueAnimator);
                break;
            case 20:
                mee meeVar = (mee) obj;
                meeVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                meeVar.f0 = valueAnimator.getAnimatedFraction();
                meeVar.invalidate();
                break;
            case 21:
                vge vgeVar = (vge) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vgeVar.b = floatValue3;
                vgeVar.setTranslationY(floatValue3);
                break;
            case 22:
                epe epeVar = (epe) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                epeVar.setAnimationIdicatorProgress(floatValue4);
                dpe dpeVar = epeVar.H;
                if (dpeVar != null) {
                    dpeVar.a(floatValue4);
                    break;
                }
                break;
            case 23:
                gqe gqeVar = (gqe) obj;
                gqeVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gqeVar.invalidate();
                break;
            case 24:
                yqe yqeVar = (yqe) obj;
                yqeVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yqeVar.x();
                break;
            case 25:
                sre sreVar = (sre) obj;
                sreVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sreVar.b.invalidate();
                break;
            case 26:
                exe exeVar = (exe) obj;
                exeVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                exeVar.invalidate();
                break;
            case 27:
                nxe nxeVar = (nxe) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nxeVar.c.setRotationY(floatValue5);
                boolean z = floatValue5 > 90.0f;
                nxeVar.d.setVisibility(z ? 4 : 0);
                nxeVar.e.setVisibility(z ? 0 : 4);
                break;
            case 28:
                kye kyeVar = (kye) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iye iyeVar = kyeVar.q;
                vye vyeVar = kyeVar.i;
                RectF rectF = kyeVar.n;
                RectF rectF2 = kyeVar.o;
                if (!kyeVar.v) {
                    kyeVar.e();
                    float interpolation = kyeVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    t42 t42Var = kyeVar.c;
                    if (t42Var != null) {
                        t42Var.V0(interpolation);
                    } else {
                        kyeVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (kyeVar.p != null && !rectF2.isEmpty()) {
                        jk2 W6 = kyeVar.e.W6(kyeVar.f);
                        jk2 jk2Var = kyeVar.p;
                        if (W6 != jk2Var) {
                            jk2Var.H0.q(false);
                            kyeVar.p = W6;
                        } else {
                            W6 = jk2Var;
                        }
                        if (W6 != null && !kyeVar.s) {
                            W6.H0.q(true);
                            sve sveVar = kyeVar.p.H0.m;
                            if (sveVar != null && sveVar.isAttachedToWindow()) {
                                rectF2.set(kyeVar.c(sveVar));
                                kyeVar.r = floatValue6;
                                float j = sw2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = ayb.B(j, 2.0f, 3.0f, j * j);
                                vyeVar.setAlpha((1.0f - B) * kyeVar.l);
                                iyeVar.setAlpha(B);
                                kyeVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - an.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                kyeVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    kyeVar.j.g(centerX2, centerY);
                                }
                                kyeVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                vyeVar.setAlpha(0.0f);
                                iyeVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            vyeVar.setAlpha(0.0f);
                            iyeVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                vye vyeVar2 = (vye) obj;
                vyeVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vyeVar2.b();
                break;
        }
    }
}
