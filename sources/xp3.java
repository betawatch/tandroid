// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xp3 extends FrameLayout {
    public static TextPaint K0;
    public static Paint L0;
    public boolean A0;
    public float B0;
    public final zm C0;
    public final zm D0;
    public final Paint E;
    public final zm E0;
    public final Paint F;
    public String[] F0;
    public final Paint G;
    public final zm G0;
    private final Path H;
    public xz4 H0;
    public lm0 I;
    public final zm I0;
    public lm0 J;
    public lm0 K;
    public lm0 L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final int[] S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final zm W;
    public final ip3 a;
    public final zm a0;
    public final nvb b;
    public final zm b0;
    public final View c;
    public final zm c0;
    public final View d;
    public final zm d0;
    public final rc e;
    public final zm e0;
    public final Drawable f;
    public final zm f0;
    public int g0;
    public final Drawable h;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final Drawable n;
    public boolean n0;
    public final RectF o0;
    public float p0;
    private final Path q0;
    public final Drawable r;
    public boolean r0;
    public final zn s;
    public final zm s0;
    public final Paint t0;
    public long u0;
    public final zm v0;
    public final Paint w;
    public final String w0;
    public final Paint x;
    public final zn x0;
    public final Paint y;
    public boolean y0;
    public boolean z0;
    public static final n63 J0 = new n63(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF M0 = new RectF();
    public static final float N0 = ul.M(36.0f);
    public static final float O0 = ul.M(8.0f);

    public xp3(Context context, nvb nvbVar, ip3 ip3Var) {
        super(context);
        this.w = new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.E = new Paint(1);
        new Paint(1);
        this.F = new Paint(1);
        Paint paint2 = new Paint(1);
        this.G = paint2;
        Path path = new Path();
        this.H = path;
        this.M = new RectF();
        this.N = new RectF();
        this.O = new RectF();
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
        this.S = new int[2];
        this.W = new zm(this, 0L, 280L, new n63(0.0f, 0.0f, 1.0f, 1.0f));
        n63 n63Var = n63.h;
        this.a0 = new zm(this, 0L, 240L, n63Var);
        n63 n63Var2 = J0;
        this.b0 = new zm(this, 0L, 460L, n63Var2);
        n63 n63Var3 = n63.g;
        this.c0 = new zm(this, 0L, 260L, n63Var3);
        this.d0 = new zm(this, 0L, 160L, n63Var);
        this.e0 = new zm(this, 0L, 160L, n63Var);
        this.f0 = new zm(this, 0L, 160L, n63Var);
        this.g0 = -1;
        this.o0 = new RectF();
        this.p0 = -1.0f;
        this.q0 = new Path();
        this.s0 = new zm(this, 0L, 300L, n63Var);
        this.t0 = new Paint(1);
        this.v0 = new zm(this, 0L, 260L, n63Var3);
        String M02 = fg6.M0(2131744931, null);
        this.w0 = M02;
        this.z0 = true;
        this.C0 = new zm(this, 0L, 380L, n63Var2);
        this.D0 = new zm(this, 0L, 260L, n63Var3);
        this.E0 = new zm(this, 0L, 260L, n63Var3);
        this.G0 = new zm(this, 0L, 160L, n63Var);
        this.I0 = new zm(this, 0L, 300L, n63Var);
        this.a = ip3Var;
        this.b = nvbVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(ul.M(10.0f), ul.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(ul.M(10.0f), ul.M(10.0f)));
        rc rcVar = new rc(context);
        this.e = rcVar;
        rcVar.setCallback(this);
        this.f = context.getResources().getDrawable(R.drawable.arrow_more).mutate();
        this.h = f10.e(context, R.drawable.chats_undo);
        this.n = f10.e(context, R.drawable.msg_settings);
        this.r = f10.e(context, R.drawable.msg_language);
        zn znVar = new zn(false, false, false);
        this.s = znVar;
        znVar.n(0.33f, 260L, n63Var3);
        znVar.A = true;
        znVar.w(ul.M(15.0f));
        znVar.x(ul.o());
        znVar.setCallback(this);
        znVar.t(fg6.M0(2131744924, null), false, true);
        zn znVar2 = new zn(false, false, false);
        this.x0 = znVar2;
        znVar2.n(0.33f, 260L, n63Var3);
        znVar2.w(ul.M(15.0f));
        znVar2.x(ul.o());
        znVar2.setCallback(this);
        znVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ul.O(1.75f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-ul.O(3.8f), ul.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(ul.O(3.8f), ul.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(ul.O(0.66f));
        f();
    }

    public static void b(Canvas canvas, String[] strArr, float f, float f2, int i, boolean z, float f3) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        float f4 = 0.0f;
        if (f3 > 0.0f) {
            if (K0 == null) {
                TextPaint textPaint = new TextPaint(1);
                K0 = textPaint;
                textPaint.setTypeface(Typeface.MONOSPACE);
                L0 = new Paint(1);
            }
            K0.setTextSize(ul.M(12.0f));
            K0.setColor(i);
            K0.setAlpha((int) (255.0f * f3));
            for (String str : strArr) {
                f4 = Math.max(f4, K0.measureText(str));
            }
            float M = ul.M(16.0f);
            float M2 = ul.M(12.0f);
            float M3 = ul.M(8.0f);
            float M4 = ul.M(14.0f);
            float g = gu2.g(M2, 2.0f, f, f4);
            RectF rectF = M0;
            rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), g, f2);
            L0.setStyle(Paint.Style.FILL);
            L0.setColor(z ? -265934287 : -167772161);
            L0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, L0);
            L0.setStyle(Paint.Style.STROKE);
            L0.setStrokeWidth(ul.O(0.66f));
            L0.setColor(z ? 654311423 : 335544320);
            L0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, L0);
            for (int i2 = 0; i2 < strArr.length; i2++) {
                canvas.drawText(strArr[i2], rectF.left + M2, (i2 * M) + rectF.top + M3 + ul.M(12.0f), K0);
            }
        }
    }

    public final void a() {
        xz4 xz4Var = this.H0;
        if (xz4Var == null || xz4Var.O) {
            return;
        }
        xz4Var.c(null);
        invalidate();
    }

    public final void c(Canvas canvas, lm0 lm0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (lm0Var != null) {
            if (lm0Var == this.I && Math.abs(this.p0 - height) > 0.5f) {
                this.p0 = height;
                lm0Var.s(height);
            }
            lm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            lm0Var.setAlpha((int) (f * 255.0f));
            lm0Var.draw(canvas);
            return;
        }
        Paint paint = this.y;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawRoundRect(rectF, height, height, paint);
        Paint paint2 = this.w;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, height, height, paint2);
        paint2.setAlpha(alpha);
        Paint paint3 = this.x;
        int alpha2 = paint3.getAlpha();
        paint3.setAlpha((int) (alpha2 * f));
        canvas.drawRoundRect(rectF, height, height, paint3);
        paint3.setAlpha(alpha2);
    }

    public final int d(float f, float f2) {
        float M = ul.M(4.0f);
        if (this.y0 && this.C0.c > 0.7f) {
            RectF rectF = this.P;
            if (!rectF.isEmpty() && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                RectF rectF2 = this.R;
                float f3 = rectF2.left - M;
                float f4 = O0;
                if (f >= f3) {
                    if (f < (f4 / 2.0f) + rectF2.right) {
                        return 3;
                    }
                }
                if (f >= rectF.left - (f4 / 2.0f) && f <= rectF.right + M) {
                    return 4;
                }
            }
        }
        if (this.T && this.W.c >= 0.7f) {
            RectF rectF3 = this.O;
            if (!rectF3.isEmpty() && f >= rectF3.left - M && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                return 2;
            }
            RectF rectF4 = this.N;
            if (!rectF4.isEmpty() && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M && f >= rectF4.left - M && f <= rectF4.right + M) {
                RectF rectF5 = this.Q;
                return (rectF5.isEmpty() || !rectF5.contains(f, Math.max(rectF4.top, Math.min(rectF4.bottom - 1.0f, f2)))) ? 0 : 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v119 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98, types: [int] */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        zn znVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        zn znVar2;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF2;
        float f8;
        float T1;
        float min;
        float f9;
        float f10;
        float f11;
        RectF rectF3;
        RectF rectF4;
        float f12;
        float f13;
        float f14;
        int M;
        Canvas canvas2 = canvas;
        boolean z4 = this.T;
        zm zmVar = this.W;
        float d = zmVar.d(z4);
        float d2 = this.a0.d(!this.T);
        if (!this.T) {
            d = Math.min(1.0f, d) * (1.0f - d2);
        }
        if (this.T || d2 < 1.0f) {
            f = d;
        } else {
            zmVar.e(true, 0.0f);
            f = 0.0f;
        }
        float d3 = this.C0.d(this.y0);
        float M2 = ul.M(6.0f) + ul.M(18.0f) + ul.M(12.0f);
        zn znVar3 = this.x0;
        float M3 = M2 + znVar3.d + ul.M(8.0f) + ul.M(8.0f) + ul.M(13.0f);
        boolean z5 = this.z0;
        zm zmVar2 = this.D0;
        if (z5) {
            this.z0 = false;
            zmVar2.e(true, M3);
        }
        this.B0 = zmVar2.e(false, M3);
        RectF rectF5 = this.M;
        if ((f > 0.0f || d3 > 0.0f) && this.a.p(rectF5)) {
            getLocationInWindow(this.S);
            rectF5.offset(-r5[0], -r5[1]);
            z = true;
        } else {
            z = false;
        }
        float f15 = O0;
        float f16 = N0;
        RectF rectF6 = this.N;
        RectF rectF7 = this.O;
        Paint paint2 = this.G;
        if (f <= 0.0f || !z) {
            znVar = znVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = d3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        } else {
            boolean z6 = this.T;
            float M4 = ul.M(36.0f);
            f3 = 2.0f;
            float d4 = this.v0.d(this.V);
            zn znVar4 = this.s;
            float f17 = znVar4.d;
            TextPaint textPaint = znVar4.a;
            float M5 = (ul.M(16.0f) * (this.V ? 1.0f : 0.0f)) + f17;
            float d5 = this.s0.d(this.r0);
            float M6 = ((1.0f - (this.r0 ? 1.0f : 0.0f)) * (ul.M(10.0f) + ul.M(14.0f) + ul.M(8.0f) + ul.M(1.0f))) + ul.M(6.0f) + ul.M(24.0f) + ul.M(12.0f) + M5 + ul.M(12.0f) + (this.r0 ? ul.M(4.0f) : 0);
            boolean z7 = this.n0;
            zm zmVar3 = this.c0;
            if (z7) {
                znVar2 = znVar3;
                this.n0 = false;
                zmVar3.e(true, M6);
            } else {
                znVar2 = znVar3;
            }
            float e = zmVar3.e(false, M6);
            float M7 = rectF5.left + ul.M(2.0f);
            if (this.y0) {
                f4 = e;
                f5 = f16 + f15 + this.B0 + f15;
            } else {
                f4 = e;
                f5 = 0.0f;
            }
            float f18 = M7 + f5;
            float M8 = rectF5.top - ul.M(8.0f);
            rectF6.set(f18, M8 - M4, f18 + f4, M8);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) > 1.0f || Math.abs(view.getTop() - rectF6.top) > 1.0f || Math.abs(view.getWidth() - rectF6.width()) > 1.0f || view.getHeight() != ((int) M4)) {
                f6 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            } else {
                f6 = M4;
            }
            xz4 xz4Var = this.H0;
            float d6 = this.I0.d((xz4Var == null || xz4Var.O) ? false : true);
            int i = this.g0;
            float d7 = this.d0.d(i == 0 || i == 1);
            RectF rectF8 = this.o0;
            if (!z6 || f >= 1.0f) {
                f7 = d7;
                rectF2 = rectF8;
                f8 = 1.0f;
                rectF2.set(rectF6);
                T1 = z6 ? 1.0f : ul.T1(0.85f, 1.0f, f);
                min = Math.min(1.0f, f) * 1.0f;
                f9 = min;
            } else {
                float max = Math.max(0.0f, f);
                float f19 = 1.0f - max;
                float pow = 1.0f - ((float) Math.pow(f19, 3.0d));
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f19) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f6;
                float max2 = Math.max(sin, ul.T1(f6 * 0.62f, rectF6.width(), pow));
                float f20 = rectF6.left;
                float f21 = rectF6.bottom;
                f7 = d7;
                rectF2 = rectF8;
                rectF2.set(f20, f21 - sin, max2 + f20, f21);
                f8 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                T1 = 1.0f;
                f9 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            }
            canvas2.save();
            float f22 = (f8 - (f7 * 0.04f)) * T1;
            float f23 = f8;
            canvas2.scale(f22, f22, rectF6.left + ul.M(18.0f), rectF6.bottom);
            if (!z6 || f >= f23 || rectF2.width() <= 0.0f) {
                float f24 = min;
                f10 = d4;
                f11 = f;
                znVar = znVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = d3;
                paint = paint2;
                c(canvas2, this.I, rectF3, f24);
                canvas2 = canvas;
                b35.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.i0, this.m0 * f24, this.l0);
            } else {
                c(canvas2, this.I, rectF2, min);
                RectF rectF9 = rectF2;
                f10 = d4;
                znVar = znVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = d3;
                paint = paint2;
                f11 = f;
                rectF4 = rectF7;
                b35.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.i0, min * this.m0, this.l0);
                this.q0.rewind();
                this.q0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.q0);
                canvas2 = canvas;
            }
            if (f9 > 0.0f) {
                float M9 = rectF3.left + ul.M(12.0f);
                float centerY = rectF3.centerY();
                int i2 = (int) (f9 * 255.0f);
                if (d5 < 1.0f) {
                    f12 = 0.01f;
                    rc rcVar = this.e;
                    rcVar.setAlpha((int) (i2 * (1.0f - d5)));
                    canvas2.save();
                    float T12 = ul.T1(1.0f, 0.6f, d5);
                    canvas2.scale(T12, T12, ul.M(12.0f) + M9, centerY);
                    f13 = 0.4f;
                    rcVar.setBounds((int) M9, (int) (centerY - ul.M(12.0f)), (int) (ul.M(24.0f) + M9), (int) (ul.M(12.0f) + centerY));
                    rcVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f12 = 0.01f;
                    f13 = 0.4f;
                }
                if (d5 > 0.0f) {
                    int i3 = this.j0;
                    Paint paint3 = this.t0;
                    paint3.setColor(i3);
                    paint3.setAlpha((int) (i2 * d5));
                    float T13 = ul.T1(0.6f, 1.0f, d5) * ul.O(5.0f);
                    RectF rectF10 = ul.P;
                    f14 = M9;
                    rectF10.set((ul.M(12.0f) + M9) - T13, centerY - T13, f14 + ul.M(12.0f) + T13, T13 + centerY);
                    canvas2.drawRoundRect(rectF10, ul.O(2.2f), ul.O(2.2f), paint3);
                } else {
                    f14 = M9;
                }
                float M10 = f14 + ul.M(6.0f) + ul.M(24.0f);
                znVar4.C = i2;
                znVar4.setBounds((int) M10, (int) (centerY - ul.M(12.0f)), (int) (ul.M(240.0f) + M10), (int) (ul.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M11 = M10 - ul.M(2.0f);
                float f25 = rectF3.top;
                boolean z8 = this.r0;
                float f26 = rectF3.right;
                if (z8) {
                    M = ul.M(6.0f);
                } else {
                    f26 = (((f26 - ul.M(10.0f)) - ul.M(14.0f)) - ul.M(8.0f)) - ul.M(1.0f);
                    M = ul.M(4.0f);
                }
                canvas2.clipRect(M11, f25, f26 - M, rectF3.bottom);
                znVar4.draw(canvas2);
                if (f10 > f12) {
                    float c = znVar4.c() + M10 + ul.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i4 = this.j0;
                    Paint paint4 = this.F;
                    paint4.setColor(i4);
                    for (?? r2 = z2; r2 < 3; r2++) {
                        float f27 = c;
                        paint4.setAlpha((int) (i2 * f10 * ((Math.max(0.0f, (float) Math.sin((((r51 - this.u0) / 1200.0f) - (((float) r2) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((ul.M(4.5f) * r2) + f27, ul.M(4.5f) + centerY, ul.O(1.4f), paint4);
                        c = f27;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M12 = (((rectF3.right - ul.M(10.0f)) - ul.M(14.0f)) - ul.M(8.0f)) - ul.M(1.0f);
                int r1 = (svb.r1(0.14f, this.j0) >>> 24) & yt7.d4;
                Paint paint5 = this.E;
                paint5.setAlpha(r1);
                int alpha = paint5.getAlpha();
                float f28 = 1.0f - d5;
                paint5.setAlpha((int) (alpha * f9 * f28));
                canvas2.drawRect(M12, centerY - ul.M(9.0f), ul.O(1.0f) + M12, ul.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z9 = this.r0;
                RectF rectF11 = this.Q;
                if (z9) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M12 - ul.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M13 = (rectF3.right - ul.M(10.0f)) - ul.M(7.0f);
                paint.setAlpha((int) (i2 * f28));
                canvas2.save();
                canvas2.translate(M13, ((centerY - ul.O(1.9f)) - ul.O(f13)) - (ul.O(1.0f) * d6));
                canvas2.drawPath(this.H, paint);
                canvas2.restore();
            } else {
                f12 = 0.01f;
                f13 = 0.4f;
            }
            canvas2.restore();
            float d8 = this.b0.d(this.U) * f11;
            if (d8 > f12) {
                float d9 = this.e0.d(this.g0 == 2 ? z3 : z2);
                rectF4.set(rectF3.right + ul.M(6.0f), rectF3.top, rectF3.right + ul.M(6.0f) + f6, rectF3.bottom);
                float T14 = (1.0f - (d9 * 0.08f)) * ul.T1(f13, 1.0f, d8);
                canvas2.save();
                canvas2.scale(T14, T14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, d8 * 1.5f) * 1.0f;
                c(canvas2, this.J, rectF4, min3);
                b35.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.i0, this.m0 * min3, this.l0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M14 = centerX - ul.M(12.0f);
                int M15 = centerY2 - ul.M(12.0f);
                int M16 = ul.M(12.0f) + centerX;
                int M17 = ul.M(12.0f) + centerY2;
                Drawable drawable = this.h;
                drawable.setBounds(M14, M15, M16, M17);
                drawable.setAlpha((int) (min3 * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            } else {
                rectF4.setEmpty();
            }
        }
        RectF rectF12 = this.P;
        if (f2 <= 0.0f || !z) {
            rectF12.setEmpty();
        } else {
            float M18 = ul.M(36.0f);
            RectF rectF13 = rectF;
            float M19 = rectF13.top - ul.M(8.0f);
            float f29 = M19 - M18;
            float M20 = rectF13.left + ul.M(f3);
            float M21 = rectF13.left + ul.M(f3) + f16;
            RectF rectF14 = this.R;
            rectF14.set(M20, f29, M21, M19);
            float f30 = rectF14.right + f15;
            rectF12.set(f30, f29, this.B0 + f30, M19);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M18)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f31 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f31));
            float B = pvb.B(max3, f3, 3.0f, max3 * max3);
            float f32 = f31 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f32));
            float d10 = this.f0.d(this.g0 == 3 ? z3 : z2);
            canvas2.save();
            float f33 = 1.0f - B;
            canvas2.translate(0.0f, ul.M(6.0f) * f33);
            float f34 = (B * 0.1f) + 0.9f;
            float B2 = pvb.B(d10, 0.06f, 1.0f, f34);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.L, rectF14, max4);
            float f35 = M18 / 2.0f;
            b35.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f35, this.i0, this.m0 * max4, this.l0);
            int centerX2 = (int) rectF14.centerX();
            int centerY3 = (int) rectF14.centerY();
            int M22 = ul.M(18.5f);
            float f36 = M22 / 2.0f;
            float f37 = centerX2 - f36;
            int round = Math.round(f37);
            float f38 = centerY3 - f36;
            int round2 = Math.round(f38);
            int round3 = Math.round(f37) + M22;
            int round4 = Math.round(f38) + M22;
            Drawable drawable2 = this.n;
            drawable2.setBounds(round, round2, round3, round4);
            float f39 = max4 * 255.0f;
            int i5 = (int) f39;
            drawable2.setAlpha(i5);
            drawable2.draw(canvas2);
            canvas2.restore();
            float d11 = this.G0.d(this.g0 == 4 ? z3 : z2);
            canvas2.save();
            canvas2.translate(0.0f, ul.M(6.0f) * f33);
            float f40 = (1.0f - (d11 * 0.04f)) * f34;
            canvas2.scale(f40, f40, rectF12.left + ul.M(18.0f), rectF12.bottom);
            c(canvas2, this.K, rectF12, max4);
            b35.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f35, this.i0, this.m0 * max4, this.l0);
            float centerY4 = rectF12.centerY();
            int M23 = (int) (rectF12.left + ul.M(12.0f));
            int M24 = (int) (centerY4 - ul.M(9.0f));
            int M25 = ul.M(18.0f) + M23;
            int M26 = ul.M(18.0f) + M24;
            Drawable drawable3 = this.r;
            drawable3.setBounds(M23, M24, M25, M26);
            drawable3.setAlpha(i5);
            drawable3.draw(canvas2);
            float M27 = (rectF12.right - ul.M(13.0f)) - ul.M(4.0f);
            float M28 = rectF12.left + ul.M(12.0f) + ul.M(18.0f) + ul.M(6.0f);
            zn znVar5 = znVar;
            znVar5.C = (int) (ul.T1(0.5f, 1.0f, this.E0.d(this.A0)) * f39);
            float O = centerY4 - ul.O(1.0f);
            znVar5.setBounds((int) M28, (int) (O - ul.M(12.0f)), (int) (M28 + ul.M(240.0f)), (int) (O + ul.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M27 - ul.M(8.0f), rectF12.bottom);
            znVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M27, centerY4 - ul.O(1.9f));
            canvas2.drawPath(this.H, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.F0, rectF13.left + ul.M(2.0f), ((rectF13.top - ul.M(8.0f)) - ul.M(36.0f)) - ul.M(8.0f), this.j0, this.i0, Math.max(0.0f, Math.min(1.0f, f32)));
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r24.g0 >= 0) goto L98;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        String[] strArr;
        Runnable runnable;
        byte b2 = 3;
        if (this.H0 != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                RectF rectF = this.N;
                if (!rectF.isEmpty()) {
                    RectF rectF2 = ul.P;
                    rectF2.set(rectF);
                    rectF2.inset(-ul.M(4.0f), -ul.M(4.0f));
                    this.h0 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                }
            }
            if (!this.h0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (actionMasked == 1) {
                this.h0 = false;
                a();
                return true;
            }
            if (actionMasked == 3) {
                this.h0 = false;
                return true;
            }
        } else {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 0) {
                int i = this.g0;
                if (i >= 0) {
                    if (actionMasked2 == 1) {
                        this.g0 = -1;
                        invalidate();
                        if (d(motionEvent.getX(), motionEvent.getY()) == i) {
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            ip3 ip3Var = this.a;
                            if (i == 0) {
                                byte b3 = ip3Var.r;
                                if (b3 == 1) {
                                    ip3Var.w();
                                } else if (b3 == 3) {
                                    ip3Var.c(ip3Var.K);
                                }
                            } else {
                                fo3 fo3Var = go3.c;
                                byte b4 = 4;
                                Runnable runnable2 = null;
                                if (i == 1) {
                                    d dVar = ip3Var.f;
                                    Context context = ip3Var.h;
                                    nvb nvbVar = ip3Var.n;
                                    byte b5 = ip3Var.r;
                                    if (b5 == 3 || b5 == 4) {
                                        xz4 xz4Var = new xz4(context, this.c, nvbVar, new bp3(ip3Var, b4));
                                        xz4Var.c0 = true;
                                        xz4Var.n = ul.M(316.0f);
                                        xz4Var.M = ul.M(220.0f);
                                        xz4Var.b0 = true;
                                        xz4Var.L = 0;
                                        int w0 = svb.w0(svb.G6, nvbVar);
                                        xz4Var.a(new ku(context, w0, svb.w0(svb.F8, nvbVar)), 44, new cp3(ip3Var, b2));
                                        String str = ip3Var.L;
                                        if (str == null) {
                                            str = jbc.C0();
                                        }
                                        if (str == null) {
                                            str = tcc.j();
                                        }
                                        fo3 fo3Var2 = new fo3(jbc.A0(jbc.F0(str, null, null, false)), 0L, null, false);
                                        fo3Var2.e = str;
                                        fo3Var2.f = R.drawable.outline_ai_translate2;
                                        hp3 hp3Var = new hp3(ip3Var.h, fo3Var2, w0, dVar.a.R, false);
                                        String M02 = fg6.M0(2131754959, null);
                                        String a = fo3Var2.a();
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                                        boolean isEmpty = TextUtils.isEmpty(a);
                                        TextView textView = hp3Var.a;
                                        if (!isEmpty) {
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            int length = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) a);
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(svb.r1(0.5f, textView.getCurrentTextColor())), length, spannableStringBuilder.length(), 33);
                                        }
                                        textView.setText(spannableStringBuilder);
                                        xz4Var.a(hp3Var, 44, null);
                                        hp3Var.setOnClickListener(new fe2(ip3Var, str, fo3Var2, w0, xz4Var, (byte) 1));
                                        ArrayList c = ip3Var.H.c();
                                        c.add(fo3Var);
                                        int size = c.size();
                                        int i2 = 0;
                                        while (i2 < size) {
                                            Object obj = c.get(i2);
                                            i2++;
                                            fo3 fo3Var3 = (fo3) obj;
                                            xz4Var.a(new hp3(ip3Var.h, fo3Var3, w0, dVar.a.R, fo3Var3 == ip3Var.K && ip3Var.J != null), 44, new aj3(ip3Var, fo3Var3, (byte) 16));
                                        }
                                        xp3 xp3Var = ip3Var.w;
                                        xp3Var.H0 = xz4Var;
                                        xp3Var.addView(xz4Var, new FrameLayout.LayoutParams(-1, -1));
                                        xp3Var.invalidate();
                                        xz4Var.setFocusableInTouchMode(true);
                                        xz4Var.setOnKeyListener(new iz1(xz4Var, (byte) 2));
                                        xz4Var.requestFocus();
                                        xz4Var.R = new cp3(ip3Var, (byte) 4);
                                        xz4Var.g();
                                    }
                                } else if (i == 3) {
                                    if (ip3Var.r == 1) {
                                        ip3Var.w();
                                    }
                                    d dVar2 = ip3Var.f;
                                    jwa jwaVar = new jwa();
                                    gw1 gw1Var = dVar2.a.E3;
                                    if (gw1Var != null) {
                                        gw1Var.presentFragment(jwaVar);
                                    }
                                } else if (i == 4) {
                                    ip3Var.w.a();
                                    Context context2 = ip3Var.h;
                                    nvb nvbVar2 = ip3Var.n;
                                    xz4 xz4Var2 = new xz4(context2, this.d, nvbVar2, new bp3(ip3Var, b2));
                                    xz4Var2.c0 = true;
                                    xz4Var2.n = ul.M(316.0f);
                                    xz4Var2.M = ul.M(200.0f);
                                    xz4Var2.b0 = true;
                                    xz4Var2.L = 0;
                                    int w02 = svb.w0(svb.G6, nvbVar2);
                                    boolean A = DictationAsr.A();
                                    xz4Var2.a(new m7(ip3Var.h, fg6.M0(2131744935, null), null, w02, A), 44, new no3((byte) 1));
                                    String[] P = DictationAsr.P();
                                    int length2 = P.length;
                                    int i3 = 0;
                                    while (i3 < length2) {
                                        String str2 = P[i3];
                                        boolean z = !A && DictationAsr.E(str2);
                                        so3 V = DictationAsr.V(str2);
                                        if (V != null) {
                                            strArr = V.d(str2);
                                            b = 0;
                                        } else {
                                            b = 0;
                                            strArr = new String[0];
                                        }
                                        int length3 = strArr.length;
                                        Context context3 = ip3Var.h;
                                        if (length3 < 2) {
                                            xz4Var2.a(new m7(context3, ip3.t(str2), null, w02, z), 44, new dp3(ip3Var, str2, b));
                                            runnable = runnable2;
                                        } else {
                                            m7 m7Var = new m7(context3, ip3.t(str2), ip3.S(DictationAsr.v0(V, str2)), w02, z);
                                            xz4Var2.a(m7Var, 54, runnable2);
                                            runnable = runnable2;
                                            m7Var.setOnClickListener(new ep3(ip3Var, V, str2, strArr, w02, z, xz4Var2));
                                        }
                                        i3++;
                                        runnable2 = runnable;
                                    }
                                    xp3 xp3Var2 = ip3Var.w;
                                    xp3Var2.H0 = xz4Var2;
                                    xp3Var2.addView(xz4Var2, new FrameLayout.LayoutParams(-1, -1));
                                    xp3Var2.invalidate();
                                    xz4Var2.setFocusableInTouchMode(true);
                                    xz4Var2.setOnKeyListener(new iz1(xz4Var2, (byte) 1));
                                    xz4Var2.requestFocus();
                                    xz4Var2.R = new cp3(ip3Var, (byte) 1);
                                    xz4Var2.g();
                                } else {
                                    String str3 = ip3Var.J;
                                    if (str3 != null && ip3Var.r == 3) {
                                        ip3Var.J = null;
                                        ip3Var.y(str3);
                                        ip3Var.K = fo3Var;
                                        ip3Var.w.setRevert(false);
                                        ip3Var.w.e(fo3Var.a(), false);
                                    }
                                }
                            }
                        }
                    } else if (actionMasked2 == 3) {
                        this.g0 = -1;
                        invalidate();
                        return true;
                    }
                    return true;
                }
                return false;
            }
            this.g0 = d(motionEvent.getX(), motionEvent.getY());
            invalidate();
        }
        return true;
    }

    public final void e(String str, boolean z) {
        if (z && !this.V) {
            this.u0 = SystemClock.uptimeMillis();
        }
        this.V = z;
        String str2 = str == null ? "" : str.toString();
        if (str2.endsWith("…")) {
            str2 = gu2.m(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = gu2.m(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        int i = svb.d6;
        nvb nvbVar = this.b;
        this.i0 = ul.B(svb.w0(i, nvbVar)) < 0.5f;
        int w0 = svb.w0(svb.G6, nvbVar);
        this.j0 = w0;
        this.k0 = w0;
        this.s.u(w0);
        this.x0.u(this.j0);
        int i2 = this.k0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.G.setColor(this.k0);
        this.h.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.r.setColorFilter(new PorterDuffColorFilter(this.k0, mode));
        this.w.setColor(this.i0 ? -651810255 : -335544321);
        this.x.setColor(this.i0 ? 654311423 : 335544320);
        this.E.setColor(svb.r1(0.14f, this.j0));
        Paint paint = this.y;
        paint.setColor(16777216);
        paint.setShadowLayer(ul.M(8.0f), 0.0f, ul.M(2.0f), this.i0 ? 1426063360 : 570425344);
        lm0 lm0Var = this.I;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        lm0 lm0Var2 = this.J;
        if (lm0Var2 != null) {
            lm0Var2.updateColors();
        }
        lm0 lm0Var3 = this.K;
        if (lm0Var3 != null) {
            lm0Var3.updateColors();
        }
        lm0 lm0Var4 = this.L;
        if (lm0Var4 != null) {
            lm0Var4.updateColors();
        }
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt != this.c && childAt != this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.H0) {
            this.H0 = null;
            invalidate();
        }
    }

    public void setDetected(String[] strArr) {
        this.F0 = strArr;
        invalidate();
    }

    public void setGearGlass(lm0 lm0Var) {
        this.L = lm0Var;
        if (lm0Var != null) {
            lm0Var.s(ul.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        if (z) {
            this.a0.e(true, 0.0f);
            this.W.e(true, 0.0f);
            this.n0 = true;
            rc rcVar = this.e;
            Objects.requireNonNull(rcVar);
            ul.f3(new qc(rcVar, (byte) 1), 160L);
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        boolean z = false;
        boolean z2 = charSequence != null;
        if (this.y0 && this.C0.c > 0.0f) {
            z = true;
        }
        if (!z) {
            this.E0.a(z2);
            this.z0 = true;
        }
        this.A0 = z2;
        if (!z2) {
            charSequence = this.w0;
        }
        this.x0.t(charSequence, z, true);
        invalidate();
    }

    public void setRevert(boolean z) {
        if (this.U == z) {
            return;
        }
        this.U = z;
        invalidate();
    }

    public void setSettings(boolean z) {
        if (this.y0 == z) {
            return;
        }
        this.y0 = z;
        if (z && this.C0.c <= 0.0f) {
            this.z0 = true;
        }
        invalidate();
    }

    public void setStopMode(boolean z) {
        if (this.r0 == z) {
            return;
        }
        this.r0 = z;
        if (!this.T) {
            this.s0.e(true, z ? 1.0f : 0.0f);
        }
        if (!z) {
            rc rcVar = this.e;
            Objects.requireNonNull(rcVar);
            ul.f3(new qc(rcVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || drawable == this.s || drawable == this.x0 || super.verifyDrawable(drawable);
    }
}
