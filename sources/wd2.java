// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wd2 extends FrameLayout implements hrd {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public int M;
    public final Rect N;
    public final RectF O;
    public no0 P;
    public float Q;
    public float R;
    public int S;
    public float T;
    public boolean U;
    public caf a;
    public final wb b;
    public final FrameLayout c;
    public final me d;
    public boolean e;
    public gt3 f;
    public a31 h;
    public a31 n;
    public eo0 r;
    public eo0 s;
    private final Path w;
    public int x;
    public float y;

    public wd2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = e38.d4;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, tzg.e(-1, -2, 80));
        me meVar = new me((byte) 13, context, (Object) this);
        this.d = meVar;
        addView(meVar, tzg.e(-1, -2, 80));
        this.b = new wb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + an.M(9.0f) + this.M;
        if (this.x != round || z) {
            this.x = round;
            int M = an.M(29.0f);
            float measuredHeight = getMeasuredHeight() - this.H;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight();
            RectF rectF = this.O;
            rectF.set(0.0f, measuredHeight, measuredWidth, measuredHeight2);
            this.w.rewind();
            float f = M;
            this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
            this.w.close();
            invalidate();
        }
    }

    public final void b() {
        int i;
        int measuredHeight;
        no0 no0Var = this.P;
        if (no0Var == null || (i = no0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.Q))) {
            return;
        }
        this.P.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        w9f w9fVar = ((eaf) this.a).r;
        int i = w9fVar != null ? w9fVar.a.f(2).d : 0;
        float c = ((eaf) this.a).c();
        me meVar = this.d;
        int childCount = meVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = meVar.getChildAt(i2);
            if (childAt instanceof j16) {
                j16 j16Var = (j16) childAt;
                j16Var.b(i);
                j16Var.c(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((eaf) this.a).d();
        this.H = ((eaf) this.a).c();
        int i2 = 0;
        this.I = ((eaf) this.a).s != 1;
        me meVar = this.d;
        boolean z = meVar.getVisibility() == 0;
        boolean z2 = this.I;
        if (z != z2) {
            meVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) meVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((eaf) this.a).x;
        if (i3 != i4) {
            layoutParams.height = i4;
            requestLayout();
        }
        a(false);
        c();
        if (this.s != null) {
            if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                i = 0;
            } else {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                i = roundedCorner == null ? 0 : roundedCorner.getRadius();
                if (roundedCorner2 != null) {
                    i2 = roundedCorner2.getRadius();
                }
            }
            this.s.u(an.M(29.0f), an.M(29.0f), i2, i, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        Canvas canvas2;
        float e;
        int[] iArr;
        float f5;
        int[] iArr2;
        float f6;
        oz1 oz1Var;
        p02 p02Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.H), getMeasuredWidth(), qz6.d(58.0f, getMeasuredHeight() - ((int) this.H), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.J);
        int measuredWidth = getMeasuredWidth() - Math.round(this.K);
        int i3 = this.M;
        Rect rect = this.N;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -an.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.R));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        gt3 gt3Var = this.f;
        if (gt3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.V.m;
            nt3 nt3Var = gt3Var.b;
            krd krdVar = nt3Var.n;
            RectF rectF = nt3Var.y;
            int[] iArr3 = nt3Var.H;
            RectF rectF2 = nt3Var.d0;
            f = 0.45f;
            rt3 rt3Var = nt3Var.x;
            f2 = 0.3f;
            e eVar = nt3Var.f;
            f3 = 1000.0f;
            eu3 eu3Var = nt3Var.w;
            f4 = 22.0f;
            if (eu3Var != null && (eu3Var.W || eu3Var.c0.c > 0.0f || eu3Var.B0 || eu3Var.F0.c > 0.0f)) {
                eu3Var.invalidate();
            }
            if (nt3Var.c0 != null) {
                boolean z = nt3Var.r == 4;
                fu3 fu3Var = nt3Var.a;
                boolean z2 = fu3Var != null && fu3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < nt3Var.a0;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = nt3Var.b;
                if (j <= 0 || uptimeMillis < j || nt3Var.b0 || z4) {
                    e = nt3Var.c0.e(nt3Var.b0 || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        nt3Var.b = 0L;
                        nt3Var.c0.f(true, 0.0f);
                        e = 0.0f;
                    } else {
                        nt3Var.c0.f(true, 1.0f);
                        e = 1.0f - nt3.M0.getInterpolation(min);
                    }
                }
                if (e <= 0.0f) {
                    nt3Var.d = false;
                    nt3Var.I(0.0f, 0.0f);
                    eVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = nt3Var.V == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    nt3Var.V = uptimeMillis2;
                    float f11 = z4 ? 0.55f : nt3Var.T;
                    float f12 = nt3Var.U;
                    float z5 = kl4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    nt3Var.U = z5;
                    if (nt3Var.b0 && !z4) {
                        float f13 = nt3Var.T;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - nt3Var.W > 1000) {
                            nt3Var.W = uptimeMillis2;
                            nt3Var.X = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - nt3Var.W) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : d93.g.getInterpolation(f14);
                    float f15 = nt3Var.X;
                    rt3Var.C = interpolation;
                    int[] iArr4 = rt3Var.B;
                    rt3Var.D = f15;
                    nt3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        wu3 wu3Var = nt3Var.I;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - nt3Var.Z) / 1000.0f;
                        Matrix matrix = wu3Var.l;
                        if (wu3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(an.M(46.0f) * uptimeMillis3, an.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            wu3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = nt3Var.a.g();
                            nt3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (nt3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float f16 = e * nt3Var.e.f(false, !nt3Var.b0 ? 1.0f : (z4 || z2 || nt3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        nt3Var.x.b(Math.min(an.M(22.0f), rectF2.height() / 2.0f), f16, f6, nt3Var.U, canvas, rectF2);
                        nt3Var.I(f16, nt3Var.c);
                        oz1Var = eVar.a.U0;
                        if (oz1Var == null && oz1Var.getVisibility() == 0 && oz1Var.getAlpha() > 0.01f && nt3Var.p(rectF)) {
                            oz1Var.getLocationInWindow(iArr5);
                            int a = rt3Var.a((oz1Var.getWidth() / 2.0f) + iArr5[0], (oz1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (rt3.c(ord.u0(ord.X5, krdVar))) {
                                f10 = gr2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = gr2.f(0.5f, a, iArr2[4]);
                                c = st3.c(11);
                            }
                            eVar.c(f16 * c, f10);
                        } else {
                            eVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = nt3Var.D0;
                        p02Var = eVar.a.I0;
                        if (p02Var != null) {
                            if (nt3Var.r == 1) {
                                boolean c2 = rt3.c(ord.u0(ord.X5, krdVar));
                                if (nt3Var.A0 == null || nt3Var.B0 != c2 || nt3Var.C0 != rt3.V) {
                                    nt3Var.B0 = c2;
                                    nt3Var.C0 = rt3.V;
                                    int i4 = ord.Ge;
                                    int u0 = ord.u0(i4, krdVar);
                                    if (c2) {
                                        u0 = rt3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = rt3.e(-7359233);
                                        i2 = rt3.e(-7411982);
                                        f8 = rt3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = gr2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f17 = gr2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = gr2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f17;
                                    }
                                    if (c2) {
                                        nt3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{gr2.f(f9, i5, f7), gr2.f(f9, i5, i2), gr2.f(f9, i5, f8), gr2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = ord.u0(i4, krdVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = gr2.p(gr2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        nt3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = an.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                nt3Var.A0.setLocalMatrix(matrix2);
                                p02Var.p1 = nt3Var.A0;
                                p02Var.invalidate();
                            } else if (p02Var.p1 != null) {
                                p02Var.p1 = null;
                                p02Var.invalidate();
                            }
                        }
                        nt3Var.e0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float f162 = e * nt3Var.e.f(false, !nt3Var.b0 ? 1.0f : (z4 || z2 || nt3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    nt3Var.x.b(Math.min(an.M(22.0f), rectF2.height() / 2.0f), f162, f6, nt3Var.U, canvas, rectF2);
                    nt3Var.I(f162, nt3Var.c);
                    oz1Var = eVar.a.U0;
                    if (oz1Var == null) {
                    }
                    eVar.c(0.0f, 0);
                    Matrix matrix22 = nt3Var.D0;
                    p02Var = eVar.a.I0;
                    if (p02Var != null) {
                    }
                    nt3Var.e0.postInvalidateOnAnimation();
                }
            }
        }
        a31 a31Var = this.h;
        if (a31Var != null && this.e) {
            Rect rect3 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) a31Var.b;
            wd2 wd2Var = (wd2) a31Var.c;
            float f18 = ChatActivityEnterView.s9;
            RectF rectF3 = chatActivityEnterView.Q6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
            if (recordCircle != null && chatActivityEnterView.P6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.l0 > 0.003f && uptimeMillis4 - recordCircle.m0 <= 100) {
                    float f19 = recordCircle.n.t;
                    sue sueVar = chatActivityEnterView.P6;
                    float max = Math.max(0.0f, Math.min(1.0f, f19));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - sueVar.d) / f3));
                    sueVar.d = uptimeMillis4;
                    float f20 = sueVar.c;
                    sueVar.c = kl4.z(1.0f, (float) Math.exp((-min3) / (max > f20 ? 0.04f : 0.18f)), max - f20, f20);
                    rectF3.set(rect3);
                    chatActivityEnterView.P6.a(canvas, rectF3, Math.min(an.M(f4), rectF3.height() / 2.0f), recordCircle.l0, uptimeMillis4, chatActivityEnterView.n5);
                    wd2Var.postInvalidateOnAnimation();
                }
            }
        }
        a31 a31Var2 = this.n;
        if (a31Var2 != null && this.e) {
            Rect rect4 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) a31Var2.b;
            wd2 wd2Var2 = (wd2) a31Var2.c;
            float f21 = ChatActivityEnterView.s9;
            RectF rectF4 = chatActivityEnterView2.O6;
            fu3 fu3Var2 = chatActivityEnterView2.B6;
            if (fu3Var2 != null && fu3Var2.d && chatActivityEnterView2.N6 != null && rt3.c(chatActivityEnterView2.M0(ord.X5))) {
                float g2 = fu3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    rt3 rt3Var2 = chatActivityEnterView2.N6;
                    if (!rt3Var2.h) {
                        rt3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.N6.b(Math.min(an.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    wd2Var2.postInvalidateOnAnimation();
                    if (this.I) {
                        this.s.draw(canvas2);
                    }
                    super.dispatchDraw(canvas);
                }
            }
        }
        canvas2 = canvas;
        if (this.I) {
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = view == this.d;
        if (z) {
            canvas.save();
            canvas.clipPath(this.s.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        this.c.setTranslationY((-this.y) - an.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - an.M(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.L;
    }

    public float getInputBubbleTop() {
        return getInputBubbleBottom() - getInputBubbleHeight();
    }

    public FrameLayout getInputIslandBubbleContainer() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e();
        c();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a(true);
        b();
        e();
        c();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        eo0 eo0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            eo0 eo0Var2 = this.r;
            this.U = (eo0Var2 != null && eo0Var2.c == 255 && eo0Var2.getBounds().contains(x, y)) || ((eo0Var = this.s) != null && eo0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.U = false;
        }
        return this.U;
    }

    public void setBackgroundWithFadeDrawable(no0 no0Var) {
        this.P = no0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.Q != f) {
            this.Q = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.S = i;
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            eo0 eo0Var = this.r;
            if (eo0Var != null) {
                eo0Var.setAlpha((int) (this.S * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.L = f;
        this.M = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.R = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(eo0 eo0Var) {
        this.r = eo0Var;
        eo0Var.r(an.M(7.0f));
        this.r.s(an.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(eo0 eo0Var) {
        this.s = eo0Var;
        eo0Var.X = true;
        eo0Var.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
        this.s.v(an.M(32.0f));
        eo0 eo0Var2 = this.s;
        eo0Var2.V.g = 0.4f;
        eo0Var2.o();
    }

    public void setWindowInsetsProvider(caf cafVar) {
        this.a = cafVar;
    }

    @Override // hrd
    public final void updateColors() {
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.s;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        invalidate();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
