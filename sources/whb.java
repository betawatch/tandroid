// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class whb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ whb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fib) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ((hib) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                umb umbVar = (umb) obj;
                umbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                umbVar.a.invalidate();
                break;
            case 3:
                bvb bvbVar = (bvb) obj;
                bvbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvbVar.C.invalidate();
                break;
            case 4:
                dzb dzbVar = (dzb) obj;
                dzbVar.getClass();
                dzbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzbVar.z0.invalidate();
                dzbVar.E0.invalidate();
                dzbVar.T1.setAlpha(dzbVar.q1);
                dzbVar.S1.invalidate();
                dzbVar.X0();
                break;
            case 5:
                dzb dzbVar2 = ((syb) obj).a;
                dzbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzbVar2.z0.invalidate();
                dzbVar2.E0.invalidate();
                dzbVar2.T1.setAlpha(dzbVar2.q1);
                dzbVar2.S1.invalidate();
                dzbVar2.X0();
                break;
            case 6:
                fzb fzbVar = (fzb) ((eo3) ((jb) obj).b).b;
                fzbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fzbVar.invalidate();
                break;
            case 7:
                ozb ozbVar = (ozb) obj;
                ozbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ozbVar.invalidate();
                break;
            case 8:
                p5c p5cVar = (p5c) obj;
                p5cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = p5cVar.a.getChildCount();
                while (r3 < childCount) {
                    int S = RecyclerView.S(p5cVar.a.getChildAt(r3));
                    int i = p5cVar.d.e;
                    if (S < i || i <= 0) {
                        p5cVar.a.getChildAt(r3).setAlpha(1.0f);
                    } else {
                        p5cVar.a.getChildAt(r3).setAlpha(p5cVar.F);
                    }
                    r3++;
                }
                break;
            case 9:
                j6c j6cVar = (j6c) obj;
                j6cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j6cVar.invalidate();
                break;
            case 10:
                f8c f8cVar = (f8c) obj;
                f8cVar.getClass();
                f8cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                c8c c8cVar = (c8c) obj;
                c8cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8cVar.m0();
                break;
            case 12:
                ((d8c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                x9c x9cVar = (x9c) obj;
                x9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9cVar.m();
                break;
            case 14:
                ((xac) obj).g(valueAnimator);
                break;
            case 15:
                aec aecVar = (aec) obj;
                aecVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aecVar.invalidate();
                break;
            case 16:
                oic oicVar = (oic) obj;
                oicVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oicVar.c0 = valueAnimator.getAnimatedFraction();
                oicVar.invalidate();
                break;
            case 17:
                lkc lkcVar = (lkc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lkcVar.b = floatValue;
                lkcVar.setTranslationY(floatValue);
                break;
            case 18:
                lrc lrcVar = (lrc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lrcVar.setAnimationIdicatorProgress(floatValue2);
                krc krcVar = lrcVar.E;
                if (krcVar != null) {
                    krcVar.a(floatValue2);
                    break;
                }
                break;
            case 19:
                msc mscVar = (msc) obj;
                mscVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.invalidate();
                break;
            case 20:
                etc etcVar = (etc) obj;
                etcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                etcVar.x();
                break;
            case 21:
                vtc vtcVar = (vtc) obj;
                vtcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vtcVar.b.invalidate();
                break;
            case 22:
                ezc ezcVar = (ezc) obj;
                ezcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezcVar.invalidate();
                break;
            case 23:
                mzc mzcVar = (mzc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzcVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                mzcVar.d.setVisibility(z ? 4 : 0);
                mzcVar.e.setVisibility(z ? 0 : 4);
                break;
            case 24:
                j0d j0dVar = (j0d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0d h0dVar = j0dVar.q;
                v0d v0dVar = j0dVar.i;
                RectF rectF = j0dVar.n;
                RectF rectF2 = j0dVar.o;
                if (!j0dVar.v) {
                    j0dVar.e();
                    float interpolation = j0dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    f32 f32Var = j0dVar.c;
                    if (f32Var != null) {
                        f32Var.V0(interpolation);
                    } else {
                        j0dVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (j0dVar.p != null && !rectF2.isEmpty()) {
                        pm1 M6 = j0dVar.e.M6(j0dVar.f);
                        pm1 pm1Var = j0dVar.p;
                        if (M6 != pm1Var) {
                            pm1Var.I0.i(false);
                            j0dVar.p = M6;
                        } else {
                            M6 = pm1Var;
                        }
                        if (M6 != null && !j0dVar.s) {
                            M6.I0.i(true);
                            sxc sxcVar = j0dVar.p.I0.m;
                            if (sxcVar != null && sxcVar.isAttachedToWindow()) {
                                rectF2.set(j0dVar.c(sxcVar));
                                j0dVar.r = floatValue4;
                                float h = lu2.h(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = kwb.B(h, 2.0f, 3.0f, h * h);
                                v0dVar.setAlpha((1.0f - B) * j0dVar.l);
                                h0dVar.setAlpha(B);
                                j0dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                j0dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    j0dVar.j.g(centerX2, centerY);
                                }
                                j0dVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                v0dVar.setAlpha(0.0f);
                                h0dVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            v0dVar.setAlpha(0.0f);
                            h0dVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 25:
                v0d v0dVar2 = (v0d) obj;
                v0dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v0dVar2.b();
                break;
            case 26:
                ((h1d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 27:
                g2d g2dVar = (g2d) obj;
                g2dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g2dVar.invalidate();
                break;
            case 28:
                i2d i2dVar = (i2d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                i2dVar.w = f5.floatValue();
                i2dVar.f.a(f5);
                View view = i2dVar.a;
                view.setAlpha(1.0f - i2d.c(0.05f, 0.45f, i2dVar.w));
                view.setScaleX(1.0f - (i2dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = i2dVar.b;
                editTextBoldCursor.setAlpha(i2d.c(0.3f, 0.9f, i2dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - i2dVar.w) * k10.d(80.0f, i2dVar.getWidth(), 0));
                i2dVar.invalidate();
                break;
            default:
                ((a3d) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
