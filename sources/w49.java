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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w49 implements Consumer {
    public final /* synthetic */ c59 a;
    public final /* synthetic */ h49 b;
    public final /* synthetic */ l49 c;

    public /* synthetic */ w49(c59 c59Var, h49 h49Var, l49 l49Var) {
        this.a = c59Var;
        this.b = h49Var;
        this.c = l49Var;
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
        Paint paint;
        int[] iArr2;
        Paint paint2;
        Canvas canvas;
        float f5;
        Canvas canvas2;
        float f6;
        float f7;
        float f8;
        h49 h49Var;
        Canvas canvas3 = (Canvas) obj;
        c59 c59Var = this.a;
        float[] fArr = c59Var.T;
        int[] iArr3 = c59Var.V;
        int[] iArr4 = c59Var.U;
        RectF rectF2 = c59Var.S;
        RectF rectF3 = c59Var.i0;
        Paint paint3 = c59Var.P;
        Paint paint4 = c59Var.K;
        int[] iArr5 = c59Var.N;
        Paint paint5 = c59Var.h0;
        int[] iArr6 = c59Var.M;
        Paint paint6 = c59Var.R;
        Matrix matrix = c59Var.Q;
        h49 h49Var2 = this.b;
        if (h49Var2.isVerticalScrollBarEnabled()) {
            h49Var2.setVerticalScrollBarEnabled(false);
        }
        if (c59Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            a59 a59Var = c59Var.h;
            if (a59Var != null) {
                c59Var.f0 = true;
                c59.a0(a59Var);
            }
        }
        if (c59Var.h == null || Float.isNaN(c59Var.L)) {
            return;
        }
        q59 q59Var = c59Var.d;
        float l = q59Var != null ? q59Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - q59Var.e6) / 150.0f)) - 1.0E-4f : !q59Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - q59Var.d6) / 470.0f) : 1.0f;
        q59 q59Var2 = c59Var.d;
        boolean z = q59Var2 != null && q59Var2.h1 > 0.5f;
        float l2 = q59Var2 != null ? Utilities.l(q59Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float v = cq1.v(f9, f9, f9, 1.0f);
        float V0 = z2 ? c59Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(h49Var2.getScaleX(), (0.25f * v) + 0.75f);
        }
        if (z2) {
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
            c59Var.d.invalidate();
        }
        if (max < f4) {
            h49Var2.postInvalidateOnAnimation();
        }
        if (h49Var2.getScaleX() != max) {
            View view = h49Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == c59Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(c59Var.L) ? h49Var2.getHeight() : Math.max(0.0f, Math.min(h49Var2.getHeight(), c59Var.L - f11));
            h49Var2.setPivotX(h49Var2.getWidth() / 2.0f);
            h49Var2.setPivotY(height);
            h49Var2.setScaleX(max);
            h49Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (h49Var2.getAlpha() != f3) {
            h49Var2.setAlpha(f3);
        }
        h49Var2.getLocationOnScreen(iArr6);
        c59Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = h49Var2.getScaleY() > 0.01f ? h49Var2.getScaleY() : 1.0f;
        float width = h49Var2.getWidth();
        if (c59Var.W == null) {
            LinearGradient j0 = c59.j0(false);
            c59Var.W = j0;
            paint4.setShader(j0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient j02 = c59.j0(true);
            c59Var.O = j02;
            paint3.setShader(j02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        l49 l49Var = this.c;
        l49Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((ol.M(12.0f) + l49Var.getHeight()) / scaleY) + f14;
        q04 q04Var = c59Var.y;
        if (q04Var != null) {
            float height2 = (f13 + l49Var.getHeight()) - c59Var.d0;
            paint2 = paint3;
            if (q04Var.L != height2) {
                q04Var.L = height2;
                q04Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        l49Var.getLocationOnScreen(c59Var.j0);
        h49Var2.getLocationOnScreen(c59Var.k0);
        float scaleX = (r0[0] - r4[0]) / h49Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((c59Var.b0 / scaleY) + scaleX, (c59Var.c0 / scaleY) + f14, ((l49Var.getWidth() - c59Var.b0) / scaleY) + scaleX, ((l49Var.getHeight() - c59Var.d0) / f15) + f14);
        paint6.setAlpha(es7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        c59Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = ol.M(10.0f);
        float f16 = ((c59Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        c59Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, ol.M(200.0f) + h49Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        q59 q59Var3 = c59Var.d;
        float f19 = 90.0f;
        if (q59Var3 != null) {
            c59Var.e0 = c59Var.r - (q59Var3.H0() - ol.M(8.0f));
            float translationY = l49Var.getTranslationY();
            float f20 = c59Var.e0;
            if (translationY != f20) {
                l49Var.setTranslationY(f20);
                l49Var.invalidate();
            }
            if (f18 >= 1.0f) {
                f7 = 1.0f;
                f8 = 1.0f;
            } else if (f18 >= 0.0f) {
                float max2 = Math.max(0.0f, Math.min(1.0f, f18));
                float f21 = 1.0f - max2;
                f7 = Math.min(1.0f, max2 / 0.35f);
                f8 = ((1.0f - ((f21 * f21) * f21)) * 0.15f) + 0.85f;
            } else {
                float max3 = Math.max(0.0f, Math.min(1.0f, ((-f18) * 150.0f) / 90.0f));
                f8 = cq1.v(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (l49Var.getScaleX() != f8) {
                l49Var.setPivotX(l49Var.getWidth() / 2.0f);
                l49Var.setPivotY(l49Var.getHeight() / 2.0f);
                l49Var.setScaleX(f8);
                l49Var.setScaleY(f8);
                l49Var.invalidate();
            }
            if (l49Var.getAlpha() != f7) {
                l49Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (h49Var = c59Var.a0) != null) {
                h49Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = c59Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= h49Var2.getChildCount()) {
                break;
            }
            View childAt = h49Var2.getChildAt(i);
            if (childAt instanceof g49) {
                g49 g49Var = (g49) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float f25 = cq1.f(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (q59.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / f25))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f25 - 1.0f)))) / f24));
                        f6 = cq1.v(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (g49Var.r != f6) {
                    g49Var.r = f6;
                    g49Var.invalidate();
                }
            } else {
                canvas2 = canvas4;
            }
            i++;
            f19 = f24;
            canvas4 = canvas2;
        }
        Canvas canvas5 = canvas4;
        if (!z3 || f23 <= 0.0f) {
            canvas = canvas5;
            f5 = 1.0f;
        } else {
            float f26 = cq1.f(f22, max4, f23, 1.0f);
            if (c59Var.g0 == null) {
                c59Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
            }
            if (l >= 0.0f) {
                float max6 = f22 - (Math.max(-1.0f, ((l * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / f26)) * f23);
                f5 = 1.0f;
                matrix.setScale(1.0f, f23);
                matrix.postTranslate(0.0f, max6 - (f23 / 2.0f));
            } else {
                f5 = 1.0f;
                float max7 = (Math.max(-1.0f, (((-l) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, f26 - 1.0f))) * f23) + max4;
                matrix.setScale(1.0f, f23);
                matrix.postTranslate(0.0f, max7 - (f23 / 2.0f));
            }
            c59Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(c59Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, h49Var2.getHeight(), paint7);
            h49Var2.invalidate();
        }
        q04 q04Var2 = c59Var.y;
        if (q04Var2 != null) {
            RectF rectF4 = q04Var2.G;
            if (q04Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = q04Var2.E;
            c59Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            h49Var2.getLocationOnScreen(iArr7);
            float scaleX2 = h49Var2.getScaleX() > 0.01f ? h49Var2.getScaleX() : f5;
            float scaleY2 = h49Var2.getScaleY() > 0.01f ? h49Var2.getScaleY() : f5;
            float f27 = iArr4[0] - iArr7[0];
            float f28 = iArr4[1] - iArr7[1];
            rectF5.set((rectF5.left + f27) / scaleX2, (rectF5.top + f28) / scaleY2, (rectF5.right + f27) / scaleX2, (rectF5.bottom + f28) / scaleY2);
            fArr[0] = fArr[0] / scaleY2;
            paint6.setAlpha((int) (fArr[1] * 255.0f));
            float f29 = fArr[0];
            canvas.drawRoundRect(rectF5, f29, f29, paint6);
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
