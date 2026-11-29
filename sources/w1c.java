// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w1c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u2c u2cVar = (u2c) obj;
                u2cVar.getClass();
                u2cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                r2c r2cVar = (r2c) obj;
                r2cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r2cVar.o0();
                break;
            case 2:
                ((s2c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                m4c m4cVar = (m4c) obj;
                m4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m4cVar.m();
                break;
            case 4:
                ((m5c) obj).g(valueAnimator);
                break;
            case 5:
                o8c o8cVar = (o8c) obj;
                o8cVar.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o8cVar.invalidate();
                break;
            case 6:
                adc adcVar = (adc) obj;
                adcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adcVar.invalidate();
                break;
            case 7:
                xec xecVar = (xec) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xecVar.b = floatValue;
                xecVar.setTranslationY(floatValue);
                break;
            case 8:
                wlc wlcVar = (wlc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wlcVar.setAnimationIdicatorProgress(floatValue2);
                vlc vlcVar = wlcVar.E;
                if (vlcVar != null) {
                    vlcVar.a(floatValue2);
                    break;
                }
                break;
            case 9:
                wmc wmcVar = (wmc) obj;
                wmcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wmcVar.invalidate();
                break;
            case 10:
                pnc pncVar = (pnc) obj;
                pncVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pncVar.x();
                break;
            case 11:
                hoc hocVar = (hoc) obj;
                hocVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hocVar.b.invalidate();
                break;
            case 12:
                otc otcVar = (otc) obj;
                otcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                otcVar.invalidate();
                break;
            case 13:
                wtc wtcVar = (wtc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wtcVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                wtcVar.d.setVisibility(z ? 4 : 0);
                wtcVar.e.setVisibility(z ? 0 : 4);
                break;
            case 14:
                suc sucVar = (suc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                quc qucVar = sucVar.q;
                evc evcVar = sucVar.i;
                RectF rectF = sucVar.n;
                RectF rectF2 = sucVar.o;
                if (!sucVar.v) {
                    sucVar.e();
                    float interpolation = sucVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    o22 o22Var = sucVar.c;
                    if (o22Var != null) {
                        o22Var.t1(interpolation);
                    } else {
                        sucVar.b.setTranslationY(r12.getHeight() * interpolation);
                    }
                    if (sucVar.p != null && !rectF2.isEmpty()) {
                        dm1 M6 = sucVar.e.M6(sucVar.f);
                        dm1 dm1Var = sucVar.p;
                        if (M6 != dm1Var) {
                            dm1Var.J0.i(false);
                            sucVar.p = M6;
                        } else {
                            M6 = dm1Var;
                        }
                        if (M6 != null && !sucVar.s) {
                            M6.J0.i(true);
                            csc cscVar = sucVar.p.J0.m;
                            if (cscVar != null && cscVar.isAttachedToWindow()) {
                                rectF2.set(sucVar.c(cscVar));
                                sucVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = yqb.B(max, 2.0f, 3.0f, max * max);
                                evcVar.setAlpha((1.0f - B) * sucVar.l);
                                qucVar.setAlpha(B);
                                sucVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - hm.L(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                sucVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    sucVar.j.g(centerX2, centerY);
                                }
                                sucVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                evcVar.setAlpha(0.0f);
                                qucVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            evcVar.setAlpha(0.0f);
                            qucVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 15:
                evc evcVar2 = (evc) obj;
                evcVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                evcVar2.b();
                break;
            case 16:
                ((qvc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 17:
                pwc pwcVar = (pwc) obj;
                pwcVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pwcVar.invalidate();
                break;
            case 18:
                twc twcVar = (twc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                twcVar.w = f5.floatValue();
                twcVar.f.a(f5);
                View view = twcVar.a;
                view.setAlpha(1.0f - twc.c(0.05f, 0.45f, twcVar.w));
                view.setScaleX(1.0f - (twcVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = twcVar.b;
                editTextBoldCursor.setAlpha(twc.c(0.3f, 0.9f, twcVar.w));
                editTextBoldCursor.setTranslationX((1.0f - twcVar.w) * b10.d(80.0f, twcVar.getWidth(), 0));
                twcVar.invalidate();
                break;
            case 19:
                ((jxc) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                ixc ixcVar = (ixc) obj;
                ixcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ixcVar.c();
                break;
            case 21:
                vxc vxcVar = (vxc) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = vxcVar.n;
                RectF rectF4 = vxcVar.o;
                if (!vxcVar.s) {
                    vxcVar.e();
                    float interpolation2 = vxcVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    o22 o22Var2 = vxcVar.a;
                    if (o22Var2 != null) {
                        o22Var2.t1(interpolation2);
                    } else {
                        vxcVar.c.setTranslationY(r8.getHeight() * interpolation2);
                    }
                    if (vxcVar.p != null && !rectF4.isEmpty()) {
                        evc pendingDiamond = vxcVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            m5c m5cVar = vxcVar.p;
                            TL_wallet.walletTransaction wallettransaction = vxcVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = m5cVar.S;
                            if (wallettransaction2 != null && k5c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(vxcVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - hm.L(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        vxcVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            vxcVar.j.g(centerX4, centerY2);
                        }
                        vxcVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 22:
                l0d l0dVar = (l0d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0dVar.V = floatValue6;
                l0dVar.W.setAlpha(floatValue6);
                l0dVar.invalidate();
                break;
            default:
                wu wuVar = (wu) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wuVar.b0 = floatValue7;
                wuVar.j(floatValue7);
                wuVar.c0.setAlpha(wuVar.b0);
                wuVar.S.setTranslationX(hm.L(56.0f) * wuVar.b0);
                wuVar.P.setTranslationX(hm.L(112.0f) * wuVar.b0);
                wuVar.invalidate();
                break;
        }
    }
}
