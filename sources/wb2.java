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
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wb2 extends FrameLayout implements bwb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public an0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public qbd a;
    public final vb b;
    public final FrameLayout c;
    public final jd d;
    public boolean e;
    public dp3 f;
    public q11 h;
    public q11 n;
    public rm0 r;
    public rm0 s;
    private final Path w;
    public int x;
    public float y;

    public wb2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = ru7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, b1f.e(-1, -2, 80));
        jd jdVar = new jd((byte) 13, context, (Object) this);
        this.d = jdVar;
        addView(jdVar, b1f.e(-1, -2, 80));
        this.b = new vb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + am.M(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int M = am.M(29.0f);
            float measuredHeight = getMeasuredHeight() - this.E;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight();
            RectF rectF = this.L;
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
        an0 an0Var = this.M;
        if (an0Var == null || (i = an0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        kbd kbdVar = ((tbd) this.a).r;
        int i = kbdVar != null ? kbdVar.a.f(2).d : 0;
        float c = ((tbd) this.a).c();
        jd jdVar = this.d;
        int childCount = jdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = jdVar.getChildAt(i2);
            if (childAt instanceof ru5) {
                ru5 ru5Var = (ru5) childAt;
                ru5Var.b(i);
                ru5Var.c(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((tbd) this.a).d();
        this.E = ((tbd) this.a).c();
        int i2 = 0;
        this.F = ((tbd) this.a).s != 1;
        jd jdVar = this.d;
        boolean z = jdVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            jdVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jdVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((tbd) this.a).x;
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
            this.s.u(am.M(29.0f), am.M(29.0f), i2, i, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0597  */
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
        float d;
        int[] iArr;
        float f5;
        int[] iArr2;
        float f6;
        by1 by1Var;
        az1 az1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), xz6.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -am.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        dp3 dp3Var = this.f;
        if (dp3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.T.m;
            kp3 kp3Var = dp3Var.b;
            ewb ewbVar = kp3Var.n;
            RectF rectF = kp3Var.y;
            int[] iArr3 = kp3Var.E;
            RectF rectF2 = kp3Var.a0;
            f = 0.45f;
            op3 op3Var = kp3Var.x;
            f2 = 0.3f;
            d dVar = kp3Var.f;
            f3 = 1000.0f;
            zp3 zp3Var = kp3Var.w;
            f4 = 22.0f;
            if (zp3Var != null && (zp3Var.T || zp3Var.W.c > 0.0f || zp3Var.y0 || zp3Var.C0.c > 0.0f)) {
                zp3Var.invalidate();
            }
            if (kp3Var.Z != null) {
                boolean z = kp3Var.r == 4;
                aq3 aq3Var = kp3Var.a;
                boolean z2 = aq3Var != null && aq3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < kp3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = kp3Var.b;
                if (j <= 0 || uptimeMillis < j || kp3Var.Y || z4) {
                    d = kp3Var.Z.d(kp3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        kp3Var.b = 0L;
                        kp3Var.Z.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        kp3Var.Z.e(true, 1.0f);
                        d = 1.0f - kp3.J0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    kp3Var.d = false;
                    kp3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = kp3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    kp3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : kp3Var.Q;
                    float f12 = kp3Var.R;
                    float A = ah4.A(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    kp3Var.R = A;
                    if (kp3Var.Y && !z4) {
                        float f13 = kp3Var.Q;
                        if (f13 > 0.3f && f13 > (A * 1.5f) + 0.08f && uptimeMillis2 - kp3Var.T > 1000) {
                            kp3Var.T = uptimeMillis2;
                            kp3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - kp3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : r63.g.getInterpolation(f14);
                    float f15 = kp3Var.U;
                    op3Var.C = interpolation;
                    int[] iArr4 = op3Var.B;
                    op3Var.D = f15;
                    kp3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        qq3 qq3Var = kp3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - kp3Var.W) / 1000.0f;
                        Matrix matrix = qq3Var.l;
                        if (qq3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(am.M(46.0f) * uptimeMillis3, am.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            qq3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = kp3Var.a.g();
                            kp3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (kp3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * kp3Var.e.e(false, !kp3Var.Y ? 1.0f : (z4 || z2 || kp3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        kp3Var.x.b(Math.min(am.M(22.0f), rectF2.height() / 2.0f), e, f6, kp3Var.R, canvas, rectF2);
                        kp3Var.I(e, kp3Var.c);
                        by1Var = dVar.a.R0;
                        if (by1Var == null && by1Var.getVisibility() == 0 && by1Var.getAlpha() > 0.01f && kp3Var.p(rectF)) {
                            by1Var.getLocationInWindow(iArr5);
                            int a = op3Var.a((by1Var.getWidth() / 2.0f) + iArr5[0], (by1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (op3.c(jwb.w0(jwb.d6, ewbVar))) {
                                f10 = vo2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = vo2.f(0.5f, a, iArr2[4]);
                                c = pp3.c(11);
                            }
                            dVar.c(e * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = kp3Var.A0;
                        az1Var = dVar.a.F0;
                        if (az1Var != null) {
                            if (kp3Var.r == 1) {
                                boolean c2 = op3.c(jwb.w0(jwb.d6, ewbVar));
                                if (kp3Var.x0 == null || kp3Var.y0 != c2 || kp3Var.z0 != op3.V) {
                                    kp3Var.y0 = c2;
                                    kp3Var.z0 = op3.V;
                                    int i4 = jwb.Me;
                                    int w0 = jwb.w0(i4, ewbVar);
                                    if (c2) {
                                        w0 = op3.d(w0);
                                    }
                                    int i5 = w0 | (-16777216);
                                    if (c2) {
                                        f7 = op3.e(-7359233);
                                        i2 = op3.e(-7411982);
                                        f8 = op3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = vo2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = vo2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = vo2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        kp3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{vo2.f(f9, i5, f7), vo2.f(f9, i5, i2), vo2.f(f9, i5, f8), vo2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int w02 = jwb.w0(i4, ewbVar);
                                        int alpha = Color.alpha(w02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = vo2.o(vo2.f(0.12f, w02 | i, iArr6[i6]), alpha);
                                        }
                                        kp3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = am.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                kp3Var.x0.setLocalMatrix(matrix2);
                                az1Var.m1 = kp3Var.x0;
                                az1Var.invalidate();
                            } else if (az1Var.m1 != null) {
                                az1Var.m1 = null;
                                az1Var.invalidate();
                            }
                        }
                        kp3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * kp3Var.e.e(false, !kp3Var.Y ? 1.0f : (z4 || z2 || kp3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    kp3Var.x.b(Math.min(am.M(22.0f), rectF2.height() / 2.0f), e2, f6, kp3Var.R, canvas, rectF2);
                    kp3Var.I(e2, kp3Var.c);
                    by1Var = dVar.a.R0;
                    if (by1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = kp3Var.A0;
                    az1Var = dVar.a.F0;
                    if (az1Var != null) {
                    }
                    kp3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        q11 q11Var = this.h;
        if (q11Var != null && this.e) {
            Rect rect3 = this.r.T.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) q11Var.b;
            wb2 wb2Var = (wb2) q11Var.c;
            RectF rectF3 = chatActivityEnterView.N6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.M6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f17 = recordCircle.n.t;
                    kwc kwcVar = chatActivityEnterView.M6;
                    float max = Math.max(0.0f, Math.min(1.0f, f17));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - kwcVar.d) / f3));
                    kwcVar.d = uptimeMillis4;
                    float f18 = kwcVar.c;
                    kwcVar.c = ah4.A(1.0f, (float) Math.exp((-min3) / (max > f18 ? 0.04f : 0.18f)), max - f18, f18);
                    rectF3.set(rect3);
                    chatActivityEnterView.M6.a(canvas, rectF3, Math.min(am.M(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    wb2Var.postInvalidateOnAnimation();
                }
            }
        }
        q11 q11Var2 = this.n;
        if (q11Var2 != null && this.e) {
            Rect rect4 = this.r.T.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) q11Var2.b;
            wb2 wb2Var2 = (wb2) q11Var2.c;
            RectF rectF4 = chatActivityEnterView2.L6;
            aq3 aq3Var2 = chatActivityEnterView2.y6;
            if (aq3Var2 != null && aq3Var2.d && chatActivityEnterView2.K6 != null && op3.c(chatActivityEnterView2.I0(jwb.d6))) {
                float g2 = aq3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    op3 op3Var2 = chatActivityEnterView2.K6;
                    if (!op3Var2.h) {
                        op3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.K6.b(Math.min(am.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    wb2Var2.postInvalidateOnAnimation();
                    if (this.F) {
                        this.s.draw(canvas2);
                    }
                    super.dispatchDraw(canvas);
                }
            }
        }
        canvas2 = canvas;
        if (this.F) {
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
        this.c.setTranslationY((-this.y) - am.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - am.M(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.I;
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
        rm0 rm0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            rm0 rm0Var2 = this.r;
            this.R = (rm0Var2 != null && rm0Var2.c == 255 && rm0Var2.getBounds().contains(x, y)) || ((rm0Var = this.s) != null && rm0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(an0 an0Var) {
        this.M = an0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            rm0 rm0Var = this.r;
            if (rm0Var != null) {
                rm0Var.setAlpha((int) (this.P * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.I = f;
        this.J = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.O = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(rm0 rm0Var) {
        this.r = rm0Var;
        rm0Var.r(am.M(7.0f));
        this.r.s(am.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(rm0 rm0Var) {
        this.s = rm0Var;
        rm0Var.V = true;
        rm0Var.t(am.M(29.0f), am.M(29.0f), 0.0f, 0.0f);
        this.s.v(am.M(32.0f));
        rm0 rm0Var2 = this.s;
        rm0Var2.T.g = 0.4f;
        rm0Var2.o();
    }

    public void setWindowInsetsProvider(qbd qbdVar) {
        this.a = qbdVar;
    }

    @Override // bwb
    public final void updateColors() {
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.s;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
