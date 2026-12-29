// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.AnimationUtils;
import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v99 implements Consumer {
    public final /* synthetic */ ba9 a;
    public final /* synthetic */ h99 b;
    public final /* synthetic */ l99 c;

    public /* synthetic */ v99(ba9 ba9Var, h99 h99Var, l99 l99Var) {
        this.a = ba9Var;
        this.b = h99Var;
        this.c = l99Var;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        int[] iArr;
        float f;
        float max;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        float f5;
        Paint paint;
        Matrix matrix;
        Canvas canvas;
        float f6;
        float f7;
        Canvas canvas2;
        float f8;
        float f9;
        float f10;
        h99 h99Var;
        float z;
        Canvas canvas3 = (Canvas) obj;
        ba9 ba9Var = this.a;
        float[] fArr = ba9Var.W;
        int[] iArr2 = ba9Var.Y;
        int[] iArr3 = ba9Var.X;
        RectF rectF2 = ba9Var.V;
        RectF rectF3 = ba9Var.l0;
        Paint paint2 = ba9Var.S;
        Paint paint3 = ba9Var.N;
        int[] iArr4 = ba9Var.Q;
        Paint paint4 = ba9Var.k0;
        int[] iArr5 = ba9Var.P;
        Paint paint5 = ba9Var.U;
        Matrix matrix2 = ba9Var.T;
        h99 h99Var2 = this.b;
        if (h99Var2.isVerticalScrollBarEnabled()) {
            h99Var2.setVerticalScrollBarEnabled(false);
        }
        if (ba9Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            z99 z99Var = ba9Var.h;
            if (z99Var != null) {
                ba9Var.i0 = true;
                ba9.i0(z99Var);
            }
        }
        if (ba9Var.h == null || Float.isNaN(ba9Var.O)) {
            return;
        }
        pa9 pa9Var = ba9Var.d;
        float l = pa9Var != null ? pa9Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - pa9Var.m6) / 150.0f)) - 1.0E-4f : !pa9Var.n6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - pa9Var.l6) / 470.0f) : 1.0f;
        pa9 pa9Var2 = ba9Var.d;
        boolean z2 = pa9Var2 != null && pa9Var2.k1 > 0.5f;
        float l2 = pa9Var2 != null ? Utilities.l(pa9Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z3 = z2;
        float f12 = oq1.f(f11, f11, f11, 1.0f);
        float V0 = z3 ? ba9Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(h99Var2.getScaleX(), (0.25f * f12) + 0.75f);
        }
        if (z3) {
            rectF = rectF2;
            f2 = 1.0f;
            f3 = Math.min(1.0f, l2 / 0.55f);
        } else {
            rectF = rectF2;
            f2 = 1.0f;
            f3 = 1.0f;
        }
        if (V0 < 0.0f || f >= f2) {
            f4 = f2;
        } else {
            f4 = f2;
            ba9Var.d.invalidate();
        }
        if (max < f4) {
            h99Var2.postInvalidateOnAnimation();
        }
        if (h99Var2.getScaleX() != max) {
            paint = paint4;
            View view = h99Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == ba9Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(ba9Var.O)) {
                z = h99Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                z = mob.z(ba9Var.O, f14, h99Var2.getHeight(), 0.0f);
            }
            h99Var2.setPivotX(h99Var2.getWidth() / 2.0f);
            h99Var2.setPivotY(z);
            h99Var2.setScaleX(max);
            h99Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (h99Var2.getAlpha() != f3) {
            h99Var2.setAlpha(f3);
        }
        h99Var2.getLocationOnScreen(iArr5);
        ba9Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = h99Var2.getScaleY() > 0.01f ? h99Var2.getScaleY() : 1.0f;
        float width = h99Var2.getWidth();
        if (ba9Var.Z == null) {
            LinearGradient r0 = ba9.r0(false);
            ba9Var.Z = r0;
            paint3.setShader(r0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient r02 = ba9.r0(true);
            ba9Var.R = r02;
            paint2.setShader(r02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        l99 l99Var = this.c;
        l99Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((nm.M(12.0f) + l99Var.getHeight()) / scaleY) + f17;
        h24 h24Var = ba9Var.y;
        if (h24Var != null) {
            float height = (f16 + l99Var.getHeight()) - ba9Var.g0;
            if (h24Var.O != height) {
                h24Var.O = height;
                h24Var.invalidate();
            }
        }
        l99Var.getLocationOnScreen(ba9Var.m0);
        h99Var2.getLocationOnScreen(ba9Var.n0);
        float scaleX = (r0[0] - r9[0]) / h99Var2.getScaleX();
        rectF3.set((ba9Var.e0 / scaleY) + scaleX, (ba9Var.f0 / scaleY) + f17, ((l99Var.getWidth() - ba9Var.e0) / scaleY) + scaleX, ((l99Var.getHeight() - ba9Var.g0) / scaleY) + f17);
        paint5.setAlpha(ex7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        ba9Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = nm.M(10.0f);
        float f18 = ((ba9Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        ba9Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, nm.M(200.0f) + h99Var2.getHeight()), paint3);
        boolean z4 = f5 < 1.0f && !z3;
        float f20 = z3 ? l2 : f5;
        pa9 pa9Var3 = ba9Var.d;
        float f21 = 90.0f;
        if (pa9Var3 != null) {
            ba9Var.h0 = ba9Var.r - (pa9Var3.H0() - nm.M(8.0f));
            float translationY = l99Var.getTranslationY();
            float f22 = ba9Var.h0;
            if (translationY != f22) {
                l99Var.setTranslationY(f22);
                l99Var.invalidate();
            }
            if (f20 >= 1.0f) {
                f9 = 1.0f;
                f10 = 1.0f;
            } else if (f20 >= 0.0f) {
                float max2 = Math.max(0.0f, Math.min(1.0f, f20));
                float f23 = 1.0f - max2;
                f9 = Math.min(1.0f, max2 / 0.35f);
                f10 = ((1.0f - ((f23 * f23) * f23)) * 0.15f) + 0.85f;
            } else {
                float max3 = Math.max(0.0f, Math.min(1.0f, ((-f20) * 150.0f) / 90.0f));
                f10 = oq1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (l99Var.getScaleX() != f10) {
                l99Var.setPivotX(l99Var.getWidth() / 2.0f);
                l99Var.setPivotY(l99Var.getHeight() / 2.0f);
                l99Var.setScaleX(f10);
                l99Var.setScaleY(f10);
                l99Var.invalidate();
            }
            if (l99Var.getAlpha() != f9) {
                l99Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (h99Var = ba9Var.d0) != null) {
                h99Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = ba9Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= h99Var2.getChildCount()) {
                break;
            }
            View childAt = h99Var2.getChildAt(i);
            if (childAt instanceof g99) {
                g99 g99Var = (g99) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z4 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = eu2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (pa9.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = oq1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (g99Var.r != f8) {
                    g99Var.r = f8;
                    g99Var.invalidate();
                }
            } else {
                f7 = f5;
                canvas2 = canvas4;
            }
            i++;
            f21 = f26;
            canvas4 = canvas2;
            f5 = f7;
        }
        float f27 = f5;
        Canvas canvas5 = canvas4;
        if (!z4 || f25 <= 0.0f) {
            canvas = canvas5;
            f6 = 1.0f;
        } else {
            float C2 = eu2.C(f24, max4, f25, 1.0f);
            if (ba9Var.j0 == null) {
                ba9Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
            }
            if (f27 >= 0.0f) {
                float max6 = f24 - (Math.max(-1.0f, ((f27 * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / C2)) * f25);
                f6 = 1.0f;
                matrix3.setScale(1.0f, f25);
                matrix3.postTranslate(0.0f, max6 - (f25 / 2.0f));
            } else {
                f6 = 1.0f;
                float max7 = (Math.max(-1.0f, (((-f27) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, C2 - 1.0f))) * f25) + max4;
                matrix3.setScale(1.0f, f25);
                matrix3.postTranslate(0.0f, max7 - (f25 / 2.0f));
            }
            ba9Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(ba9Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, h99Var2.getHeight(), paint6);
            h99Var2.invalidate();
        }
        h24 h24Var2 = ba9Var.y;
        if (h24Var2 != null) {
            RectF rectF4 = h24Var2.J;
            if (h24Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = h24Var2.H;
            ba9Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            h99Var2.getLocationOnScreen(iArr6);
            float scaleX2 = h99Var2.getScaleX() > 0.01f ? h99Var2.getScaleX() : f6;
            float scaleY2 = h99Var2.getScaleY() > 0.01f ? h99Var2.getScaleY() : f6;
            float f28 = iArr3[0] - iArr6[0];
            float f29 = iArr3[1] - iArr6[1];
            rectF5.set((rectF5.left + f28) / scaleX2, (rectF5.top + f29) / scaleY2, (rectF5.right + f28) / scaleX2, (rectF5.bottom + f29) / scaleY2);
            fArr[0] = fArr[0] / scaleY2;
            paint5.setAlpha((int) (fArr[1] * 255.0f));
            float f30 = fArr[0];
            canvas.drawRoundRect(rectF5, f30, f30, paint5);
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
