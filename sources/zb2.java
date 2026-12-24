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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zb2 extends FrameLayout implements h0c {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public ym0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public hhd a;
    public final wb b;
    public final FrameLayout c;
    public final kd d;
    public boolean e;
    public vp3 f;
    public n11 h;
    public n11 n;
    public qm0 r;
    public qm0 s;
    private final Path w;
    public int x;
    public float y;

    public zb2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = xw7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, n6f.e(-1, -2, 80));
        kd kdVar = new kd((byte) 13, context, (Object) this);
        this.d = kdVar;
        addView(kdVar, n6f.e(-1, -2, 80));
        this.b = new wb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + bm.M(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int M = bm.M(29.0f);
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
        ym0 ym0Var = this.M;
        if (ym0Var == null || (i = ym0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        bhd bhdVar = ((jhd) this.a).r;
        int i = bhdVar != null ? bhdVar.a.f(2).d : 0;
        float c = ((jhd) this.a).c();
        kd kdVar = this.d;
        int childCount = kdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = kdVar.getChildAt(i2);
            if (childAt instanceof bw5) {
                bw5 bw5Var = (bw5) childAt;
                bw5Var.b(i);
                bw5Var.c(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((jhd) this.a).d();
        this.E = ((jhd) this.a).c();
        int i2 = 0;
        this.F = ((jhd) this.a).s != 1;
        kd kdVar = this.d;
        boolean z = kdVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            kdVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((jhd) this.a).x;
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
            this.s.u(bm.M(29.0f), bm.M(29.0f), i2, i, true);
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
        float e;
        int[] iArr;
        float f5;
        int[] iArr2;
        float f6;
        ux1 ux1Var;
        ty1 ty1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), j47.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -bm.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        vp3 vp3Var = this.f;
        if (vp3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.S.m;
            cq3 cq3Var = vp3Var.b;
            k0c k0cVar = cq3Var.n;
            RectF rectF = cq3Var.y;
            int[] iArr3 = cq3Var.E;
            RectF rectF2 = cq3Var.a0;
            f = 0.45f;
            gq3 gq3Var = cq3Var.x;
            f2 = 0.3f;
            d dVar = cq3Var.f;
            f3 = 1000.0f;
            sq3 sq3Var = cq3Var.w;
            f4 = 22.0f;
            if (sq3Var != null && (sq3Var.T || sq3Var.W.c > 0.0f || sq3Var.y0 || sq3Var.C0.c > 0.0f)) {
                sq3Var.invalidate();
            }
            if (cq3Var.Z != null) {
                boolean z = cq3Var.r == 4;
                tq3 tq3Var = cq3Var.a;
                boolean z2 = tq3Var != null && tq3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < cq3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = cq3Var.b;
                if (j <= 0 || uptimeMillis < j || cq3Var.Y || z4) {
                    e = cq3Var.Z.e(cq3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        cq3Var.b = 0L;
                        cq3Var.Z.f(true, 0.0f);
                        e = 0.0f;
                    } else {
                        cq3Var.Z.f(true, 1.0f);
                        e = 1.0f - cq3.J0.getInterpolation(min);
                    }
                }
                if (e <= 0.0f) {
                    cq3Var.d = false;
                    cq3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = cq3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    cq3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : cq3Var.Q;
                    float f12 = cq3Var.R;
                    float z5 = ho4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    cq3Var.R = z5;
                    if (cq3Var.Y && !z4) {
                        float f13 = cq3Var.Q;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - cq3Var.T > 1000) {
                            cq3Var.T = uptimeMillis2;
                            cq3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - cq3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : a73.g.getInterpolation(f14);
                    float f15 = cq3Var.U;
                    gq3Var.C = interpolation;
                    int[] iArr4 = gq3Var.B;
                    gq3Var.D = f15;
                    cq3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        kr3 kr3Var = cq3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - cq3Var.W) / 1000.0f;
                        Matrix matrix = kr3Var.l;
                        if (kr3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(bm.M(46.0f) * uptimeMillis3, bm.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            kr3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = cq3Var.a.g();
                            cq3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (cq3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float f16 = e * cq3Var.e.f(false, !cq3Var.Y ? 1.0f : (z4 || z2 || cq3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        cq3Var.x.b(Math.min(bm.M(22.0f), rectF2.height() / 2.0f), f16, f6, cq3Var.R, canvas, rectF2);
                        cq3Var.I(f16, cq3Var.c);
                        ux1Var = dVar.a.R0;
                        if (ux1Var == null && ux1Var.getVisibility() == 0 && ux1Var.getAlpha() > 0.01f && cq3Var.p(rectF)) {
                            ux1Var.getLocationInWindow(iArr5);
                            int a = gq3Var.a((ux1Var.getWidth() / 2.0f) + iArr5[0], (ux1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (gq3.c(p0c.u0(p0c.X5, k0cVar))) {
                                f10 = fp2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = fp2.f(0.5f, a, iArr2[4]);
                                c = hq3.c(11);
                            }
                            dVar.c(f16 * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = cq3Var.A0;
                        ty1Var = dVar.a.F0;
                        if (ty1Var != null) {
                            if (cq3Var.r == 1) {
                                boolean c2 = gq3.c(p0c.u0(p0c.X5, k0cVar));
                                if (cq3Var.x0 == null || cq3Var.y0 != c2 || cq3Var.z0 != gq3.V) {
                                    cq3Var.y0 = c2;
                                    cq3Var.z0 = gq3.V;
                                    int i4 = p0c.Ge;
                                    int u0 = p0c.u0(i4, k0cVar);
                                    if (c2) {
                                        u0 = gq3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = gq3.e(-7359233);
                                        i2 = gq3.e(-7411982);
                                        f8 = gq3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = fp2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f17 = fp2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = fp2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f17;
                                    }
                                    if (c2) {
                                        cq3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{fp2.f(f9, i5, f7), fp2.f(f9, i5, i2), fp2.f(f9, i5, f8), fp2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = p0c.u0(i4, k0cVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = fp2.p(fp2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        cq3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = bm.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                cq3Var.x0.setLocalMatrix(matrix2);
                                ty1Var.m1 = cq3Var.x0;
                                ty1Var.invalidate();
                            } else if (ty1Var.m1 != null) {
                                ty1Var.m1 = null;
                                ty1Var.invalidate();
                            }
                        }
                        cq3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float f162 = e * cq3Var.e.f(false, !cq3Var.Y ? 1.0f : (z4 || z2 || cq3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    cq3Var.x.b(Math.min(bm.M(22.0f), rectF2.height() / 2.0f), f162, f6, cq3Var.R, canvas, rectF2);
                    cq3Var.I(f162, cq3Var.c);
                    ux1Var = dVar.a.R0;
                    if (ux1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = cq3Var.A0;
                    ty1Var = dVar.a.F0;
                    if (ty1Var != null) {
                    }
                    cq3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        n11 n11Var = this.h;
        if (n11Var != null && this.e) {
            Rect rect3 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) n11Var.b;
            zb2 zb2Var = (zb2) n11Var.c;
            RectF rectF3 = chatActivityEnterView.N6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.M6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f18 = recordCircle.n.t;
                    x1d x1dVar = chatActivityEnterView.M6;
                    float max = Math.max(0.0f, Math.min(1.0f, f18));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - x1dVar.d) / f3));
                    x1dVar.d = uptimeMillis4;
                    float f19 = x1dVar.c;
                    x1dVar.c = ho4.z(1.0f, (float) Math.exp((-min3) / (max > f19 ? 0.04f : 0.18f)), max - f19, f19);
                    rectF3.set(rect3);
                    chatActivityEnterView.M6.a(canvas, rectF3, Math.min(bm.M(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    zb2Var.postInvalidateOnAnimation();
                }
            }
        }
        n11 n11Var2 = this.n;
        if (n11Var2 != null && this.e) {
            Rect rect4 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) n11Var2.b;
            zb2 zb2Var2 = (zb2) n11Var2.c;
            RectF rectF4 = chatActivityEnterView2.L6;
            tq3 tq3Var2 = chatActivityEnterView2.y6;
            if (tq3Var2 != null && tq3Var2.d && chatActivityEnterView2.K6 != null && gq3.c(chatActivityEnterView2.J0(p0c.X5))) {
                float g2 = tq3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    gq3 gq3Var2 = chatActivityEnterView2.K6;
                    if (!gq3Var2.h) {
                        gq3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.K6.b(Math.min(bm.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    zb2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - bm.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - bm.M(9.0f);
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
        qm0 qm0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            qm0 qm0Var2 = this.r;
            this.R = (qm0Var2 != null && qm0Var2.c == 255 && qm0Var2.getBounds().contains(x, y)) || ((qm0Var = this.s) != null && qm0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(ym0 ym0Var) {
        this.M = ym0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            qm0 qm0Var = this.r;
            if (qm0Var != null) {
                qm0Var.setAlpha((int) (this.P * f));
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

    public void setInputIslandBubbleDrawable(qm0 qm0Var) {
        this.r = qm0Var;
        qm0Var.r(bm.M(7.0f));
        this.r.s(bm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(qm0 qm0Var) {
        this.s = qm0Var;
        qm0Var.U = true;
        qm0Var.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        this.s.v(bm.M(32.0f));
        qm0 qm0Var2 = this.s;
        qm0Var2.S.g = 0.4f;
        qm0Var2.o();
    }

    public void setWindowInsetsProvider(hhd hhdVar) {
        this.a = hhdVar;
    }

    @Override // h0c
    public final void updateColors() {
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        qm0 qm0Var2 = this.s;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        invalidate();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
