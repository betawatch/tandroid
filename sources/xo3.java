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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xo3 extends FrameLayout {
    public static TextPaint K0;
    public static Paint L0;
    public boolean A0;
    public float B0;
    public final lm C0;
    public final lm D0;
    public final Paint E;
    public final lm E0;
    public final Paint F;
    public String[] F0;
    public final Paint G;
    public final lm G0;
    private final Path H;
    public ny4 H0;
    public ul0 I;
    public final lm I0;
    public ul0 J;
    public ul0 K;
    public ul0 L;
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
    public final lm W;
    public final ho3 a;
    public final lm a0;
    public final atb b;
    public final lm b0;
    public final View c;
    public final lm c0;
    public final View d;
    public final lm d0;
    public final gc e;
    public final lm e0;
    public final Drawable f;
    public final lm f0;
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
    public final gn s;
    public final lm s0;
    public final Paint t0;
    public long u0;
    public final lm v0;
    public final Paint w;
    public final String w0;
    public final Paint x;
    public final gn x0;
    public final Paint y;
    public boolean y0;
    public boolean z0;
    public static final q53 J0 = new q53(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF M0 = new RectF();
    public static final float N0 = gl.M(36.0f);
    public static final float O0 = gl.M(8.0f);

    public xo3(Context context, atb atbVar, ho3 ho3Var) {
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
        this.W = new lm(this, 0L, 280L, new q53(0.0f, 0.0f, 1.0f, 1.0f));
        q53 q53Var = q53.h;
        this.a0 = new lm(this, 0L, 240L, q53Var);
        q53 q53Var2 = J0;
        this.b0 = new lm(this, 0L, 460L, q53Var2);
        q53 q53Var3 = q53.g;
        this.c0 = new lm(this, 0L, 260L, q53Var3);
        this.d0 = new lm(this, 0L, 160L, q53Var);
        this.e0 = new lm(this, 0L, 160L, q53Var);
        this.f0 = new lm(this, 0L, 160L, q53Var);
        this.g0 = -1;
        this.o0 = new RectF();
        this.p0 = -1.0f;
        this.q0 = new Path();
        this.s0 = new lm(this, 0L, 300L, q53Var);
        this.t0 = new Paint(1);
        this.v0 = new lm(this, 0L, 260L, q53Var3);
        String M02 = ue6.M0(2131744973, null);
        this.w0 = M02;
        this.z0 = true;
        this.C0 = new lm(this, 0L, 380L, q53Var2);
        this.D0 = new lm(this, 0L, 260L, q53Var3);
        this.E0 = new lm(this, 0L, 260L, q53Var3);
        this.G0 = new lm(this, 0L, 160L, q53Var);
        this.I0 = new lm(this, 0L, 300L, q53Var);
        this.a = ho3Var;
        this.b = atbVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(gl.M(10.0f), gl.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(gl.M(10.0f), gl.M(10.0f)));
        gc gcVar = new gc(context);
        this.e = gcVar;
        gcVar.setCallback(this);
        this.f = context.getResources().getDrawable(R.drawable.arrow_more).mutate();
        this.h = m00.e(context, R.drawable.chats_undo);
        this.n = m00.e(context, R.drawable.msg_settings);
        this.r = m00.e(context, R.drawable.msg_language);
        gn gnVar = new gn(false, false, false);
        this.s = gnVar;
        gnVar.n(0.33f, 260L, q53Var3);
        gnVar.A = true;
        gnVar.w(gl.M(15.0f));
        gnVar.x(gl.o());
        gnVar.setCallback(this);
        gnVar.t(ue6.M0(2131744966, null), false, true);
        gn gnVar2 = new gn(false, false, false);
        this.x0 = gnVar2;
        gnVar2.n(0.33f, 260L, q53Var3);
        gnVar2.w(gl.M(15.0f));
        gnVar2.x(gl.o());
        gnVar2.setCallback(this);
        gnVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(gl.O(1.75f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-gl.O(3.8f), gl.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(gl.O(3.8f), gl.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(gl.O(0.66f));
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
            K0.setTextSize(gl.M(12.0f));
            K0.setColor(i);
            K0.setAlpha((int) (255.0f * f3));
            for (String str : strArr) {
                f4 = Math.max(f4, K0.measureText(str));
            }
            float M = gl.M(16.0f);
            float M2 = gl.M(12.0f);
            float M3 = gl.M(8.0f);
            float M4 = gl.M(14.0f);
            float i2 = et2.i(M2, 2.0f, f, f4);
            RectF rectF = M0;
            rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), i2, f2);
            L0.setStyle(Paint.Style.FILL);
            L0.setColor(z ? -265934287 : -167772161);
            L0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, L0);
            L0.setStyle(Paint.Style.STROKE);
            L0.setStrokeWidth(gl.O(0.66f));
            L0.setColor(z ? 654311423 : 335544320);
            L0.setAlpha((int) (r11.getAlpha() * f3));
            canvas.drawRoundRect(rectF, M4, M4, L0);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                canvas.drawText(strArr[i3], rectF.left + M2, (i3 * M) + rectF.top + M3 + gl.M(12.0f), K0);
            }
        }
    }

    public final void a() {
        ny4 ny4Var = this.H0;
        if (ny4Var == null || ny4Var.O) {
            return;
        }
        ny4Var.c(null);
        invalidate();
    }

    public final void c(Canvas canvas, ul0 ul0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (ul0Var != null) {
            if (ul0Var == this.I && Math.abs(this.p0 - height) > 0.5f) {
                this.p0 = height;
                ul0Var.s(height);
            }
            ul0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            ul0Var.setAlpha((int) (f * 255.0f));
            ul0Var.draw(canvas);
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
        float M = gl.M(4.0f);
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
        gn gnVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        gn gnVar2;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF2;
        float f8;
        float S1;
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
        lm lmVar = this.W;
        float d = lmVar.d(z4);
        float d2 = this.a0.d(!this.T);
        if (!this.T) {
            d = Math.min(1.0f, d) * (1.0f - d2);
        }
        if (this.T || d2 < 1.0f) {
            f = d;
        } else {
            lmVar.e(true, 0.0f);
            f = 0.0f;
        }
        float d3 = this.C0.d(this.y0);
        float M2 = gl.M(6.0f) + gl.M(18.0f) + gl.M(12.0f);
        gn gnVar3 = this.x0;
        float M3 = M2 + gnVar3.d + gl.M(8.0f) + gl.M(8.0f) + gl.M(13.0f);
        boolean z5 = this.z0;
        lm lmVar2 = this.D0;
        if (z5) {
            this.z0 = false;
            lmVar2.e(true, M3);
        }
        this.B0 = lmVar2.e(false, M3);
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
            gnVar = gnVar3;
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
            float M4 = gl.M(36.0f);
            f3 = 2.0f;
            float d4 = this.v0.d(this.V);
            gn gnVar4 = this.s;
            float f17 = gnVar4.d;
            TextPaint textPaint = gnVar4.a;
            float M5 = (gl.M(16.0f) * (this.V ? 1.0f : 0.0f)) + f17;
            float d5 = this.s0.d(this.r0);
            float M6 = ((1.0f - (this.r0 ? 1.0f : 0.0f)) * (gl.M(10.0f) + gl.M(14.0f) + gl.M(8.0f) + gl.M(1.0f))) + gl.M(6.0f) + gl.M(24.0f) + gl.M(12.0f) + M5 + gl.M(12.0f) + (this.r0 ? gl.M(4.0f) : 0);
            boolean z7 = this.n0;
            lm lmVar3 = this.c0;
            if (z7) {
                gnVar2 = gnVar3;
                this.n0 = false;
                lmVar3.e(true, M6);
            } else {
                gnVar2 = gnVar3;
            }
            float e = lmVar3.e(false, M6);
            float M7 = rectF5.left + gl.M(2.0f);
            if (this.y0) {
                f4 = e;
                f5 = f16 + f15 + this.B0 + f15;
            } else {
                f4 = e;
                f5 = 0.0f;
            }
            float f18 = M7 + f5;
            float M8 = rectF5.top - gl.M(8.0f);
            rectF6.set(f18, M8 - M4, f18 + f4, M8);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) > 1.0f || Math.abs(view.getTop() - rectF6.top) > 1.0f || Math.abs(view.getWidth() - rectF6.width()) > 1.0f || view.getHeight() != ((int) M4)) {
                f6 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            } else {
                f6 = M4;
            }
            ny4 ny4Var = this.H0;
            float d6 = this.I0.d((ny4Var == null || ny4Var.O) ? false : true);
            int i = this.g0;
            float d7 = this.d0.d(i == 0 || i == 1);
            RectF rectF8 = this.o0;
            if (!z6 || f >= 1.0f) {
                f7 = d7;
                rectF2 = rectF8;
                f8 = 1.0f;
                rectF2.set(rectF6);
                S1 = z6 ? 1.0f : gl.S1(0.85f, 1.0f, f);
                min = Math.min(1.0f, f) * 1.0f;
                f9 = min;
            } else {
                float max = Math.max(0.0f, f);
                float f19 = 1.0f - max;
                float pow = 1.0f - ((float) Math.pow(f19, 3.0d));
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f19) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f6;
                float max2 = Math.max(sin, gl.S1(f6 * 0.62f, rectF6.width(), pow));
                float f20 = rectF6.left;
                float f21 = rectF6.bottom;
                f7 = d7;
                rectF2 = rectF8;
                rectF2.set(f20, f21 - sin, max2 + f20, f21);
                f8 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                S1 = 1.0f;
                f9 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            }
            canvas2.save();
            float f22 = (f8 - (f7 * 0.04f)) * S1;
            float f23 = f8;
            canvas2.scale(f22, f22, rectF6.left + gl.M(18.0f), rectF6.bottom);
            if (!z6 || f >= f23 || rectF2.width() <= 0.0f) {
                float f24 = min;
                f10 = d4;
                f11 = f;
                gnVar = gnVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = d3;
                paint = paint2;
                c(canvas2, this.I, rectF3, f24);
                canvas2 = canvas;
                r15.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.i0, this.m0 * f24, this.l0);
            } else {
                c(canvas2, this.I, rectF2, min);
                RectF rectF9 = rectF2;
                f10 = d4;
                gnVar = gnVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = d3;
                paint = paint2;
                f11 = f;
                rectF4 = rectF7;
                r15.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.i0, min * this.m0, this.l0);
                this.q0.rewind();
                this.q0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.q0);
                canvas2 = canvas;
            }
            if (f9 > 0.0f) {
                float M9 = rectF3.left + gl.M(12.0f);
                float centerY = rectF3.centerY();
                int i2 = (int) (f9 * 255.0f);
                if (d5 < 1.0f) {
                    f12 = 0.01f;
                    gc gcVar = this.e;
                    gcVar.setAlpha((int) (i2 * (1.0f - d5)));
                    canvas2.save();
                    float S12 = gl.S1(1.0f, 0.6f, d5);
                    canvas2.scale(S12, S12, gl.M(12.0f) + M9, centerY);
                    f13 = 0.4f;
                    gcVar.setBounds((int) M9, (int) (centerY - gl.M(12.0f)), (int) (gl.M(24.0f) + M9), (int) (gl.M(12.0f) + centerY));
                    gcVar.draw(canvas2);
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
                    float S13 = gl.S1(0.6f, 1.0f, d5) * gl.O(5.0f);
                    RectF rectF10 = gl.P;
                    f14 = M9;
                    rectF10.set((gl.M(12.0f) + M9) - S13, centerY - S13, f14 + gl.M(12.0f) + S13, S13 + centerY);
                    canvas2.drawRoundRect(rectF10, gl.O(2.2f), gl.O(2.2f), paint3);
                } else {
                    f14 = M9;
                }
                float M10 = f14 + gl.M(6.0f) + gl.M(24.0f);
                gnVar4.C = i2;
                gnVar4.setBounds((int) M10, (int) (centerY - gl.M(12.0f)), (int) (gl.M(240.0f) + M10), (int) (gl.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M11 = M10 - gl.M(2.0f);
                float f25 = rectF3.top;
                boolean z8 = this.r0;
                float f26 = rectF3.right;
                if (z8) {
                    M = gl.M(6.0f);
                } else {
                    f26 = (((f26 - gl.M(10.0f)) - gl.M(14.0f)) - gl.M(8.0f)) - gl.M(1.0f);
                    M = gl.M(4.0f);
                }
                canvas2.clipRect(M11, f25, f26 - M, rectF3.bottom);
                gnVar4.draw(canvas2);
                if (f10 > f12) {
                    float c = gnVar4.c() + M10 + gl.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i4 = this.j0;
                    Paint paint4 = this.F;
                    paint4.setColor(i4);
                    for (?? r2 = z2; r2 < 3; r2++) {
                        float f27 = c;
                        paint4.setAlpha((int) (i2 * f10 * ((Math.max(0.0f, (float) Math.sin((((r51 - this.u0) / 1200.0f) - (((float) r2) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((gl.M(4.5f) * r2) + f27, gl.M(4.5f) + centerY, gl.O(1.4f), paint4);
                        c = f27;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M12 = (((rectF3.right - gl.M(10.0f)) - gl.M(14.0f)) - gl.M(8.0f)) - gl.M(1.0f);
                int p1 = (etb.p1(0.14f, this.j0) >>> 24) & or7.d4;
                Paint paint5 = this.E;
                paint5.setAlpha(p1);
                int alpha = paint5.getAlpha();
                float f28 = 1.0f - d5;
                paint5.setAlpha((int) (alpha * f9 * f28));
                canvas2.drawRect(M12, centerY - gl.M(9.0f), gl.O(1.0f) + M12, gl.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z9 = this.r0;
                RectF rectF11 = this.Q;
                if (z9) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M12 - gl.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M13 = (rectF3.right - gl.M(10.0f)) - gl.M(7.0f);
                paint.setAlpha((int) (i2 * f28));
                canvas2.save();
                canvas2.translate(M13, ((centerY - gl.O(1.9f)) - gl.O(f13)) - (gl.O(1.0f) * d6));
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
                rectF4.set(rectF3.right + gl.M(6.0f), rectF3.top, rectF3.right + gl.M(6.0f) + f6, rectF3.bottom);
                float S14 = (1.0f - (d9 * 0.08f)) * gl.S1(f13, 1.0f, d8);
                canvas2.save();
                canvas2.scale(S14, S14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, d8 * 1.5f) * 1.0f;
                c(canvas2, this.J, rectF4, min3);
                r15.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.i0, this.m0 * min3, this.l0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M14 = centerX - gl.M(12.0f);
                int M15 = centerY2 - gl.M(12.0f);
                int M16 = gl.M(12.0f) + centerX;
                int M17 = gl.M(12.0f) + centerY2;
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
            float M18 = gl.M(36.0f);
            RectF rectF13 = rectF;
            float M19 = rectF13.top - gl.M(8.0f);
            float f29 = M19 - M18;
            float M20 = rectF13.left + gl.M(f3);
            float M21 = rectF13.left + gl.M(f3) + f16;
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
            float B = psb.B(max3, f3, 3.0f, max3 * max3);
            float f32 = f31 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f32));
            float d10 = this.f0.d(this.g0 == 3 ? z3 : z2);
            canvas2.save();
            float f33 = 1.0f - B;
            canvas2.translate(0.0f, gl.M(6.0f) * f33);
            float f34 = (B * 0.1f) + 0.9f;
            float B2 = psb.B(d10, 0.06f, 1.0f, f34);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.L, rectF14, max4);
            float f35 = M18 / 2.0f;
            r15.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f35, this.i0, this.m0 * max4, this.l0);
            int centerX2 = (int) rectF14.centerX();
            int centerY3 = (int) rectF14.centerY();
            int M22 = gl.M(18.5f);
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
            canvas2.translate(0.0f, gl.M(6.0f) * f33);
            float f40 = (1.0f - (d11 * 0.04f)) * f34;
            canvas2.scale(f40, f40, rectF12.left + gl.M(18.0f), rectF12.bottom);
            c(canvas2, this.K, rectF12, max4);
            r15.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f35, this.i0, this.m0 * max4, this.l0);
            float centerY4 = rectF12.centerY();
            int M23 = (int) (rectF12.left + gl.M(12.0f));
            int M24 = (int) (centerY4 - gl.M(9.0f));
            int M25 = gl.M(18.0f) + M23;
            int M26 = gl.M(18.0f) + M24;
            Drawable drawable3 = this.r;
            drawable3.setBounds(M23, M24, M25, M26);
            drawable3.setAlpha(i5);
            drawable3.draw(canvas2);
            float M27 = (rectF12.right - gl.M(13.0f)) - gl.M(4.0f);
            float M28 = rectF12.left + gl.M(12.0f) + gl.M(18.0f) + gl.M(6.0f);
            gn gnVar5 = gnVar;
            gnVar5.C = (int) (gl.S1(0.5f, 1.0f, this.E0.d(this.A0)) * f39);
            float O = centerY4 - gl.O(1.0f);
            gnVar5.setBounds((int) M28, (int) (O - gl.M(12.0f)), (int) (M28 + gl.M(240.0f)), (int) (O + gl.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M27 - gl.M(8.0f), rectF12.bottom);
            gnVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M27, centerY4 - gl.O(1.9f));
            canvas2.drawPath(this.H, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.F0, rectF13.left + gl.M(2.0f), ((rectF13.top - gl.M(8.0f)) - gl.M(36.0f)) - gl.M(8.0f), this.j0, this.i0, Math.max(0.0f, Math.min(1.0f, f32)));
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r22.g0 >= 0) goto L98;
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
        boolean z = true;
        if (this.H0 != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                RectF rectF = this.N;
                if (!rectF.isEmpty()) {
                    RectF rectF2 = gl.P;
                    rectF2.set(rectF);
                    rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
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
                            ho3 ho3Var = this.a;
                            if (i == 0) {
                                byte b3 = ho3Var.r;
                                if (b3 == 1) {
                                    ho3Var.w();
                                } else if (b3 == 3) {
                                    ho3Var.c(ho3Var.K);
                                }
                            } else {
                                gn3 gn3Var = hn3.c;
                                byte b4 = 4;
                                Runnable runnable2 = null;
                                if (i == 1) {
                                    d dVar = ho3Var.f;
                                    Context context = ho3Var.h;
                                    atb atbVar = ho3Var.n;
                                    byte b5 = ho3Var.r;
                                    if (b5 == 3 || b5 == 4) {
                                        ny4 ny4Var = new ny4(context, this.c, atbVar, new zn3(ho3Var, b4));
                                        ny4Var.c0 = true;
                                        ny4Var.n = gl.M(316.0f);
                                        ny4Var.M = gl.M(220.0f);
                                        ny4Var.b0 = true;
                                        ny4Var.L = 0;
                                        int v0 = etb.v0(etb.G6, atbVar);
                                        ny4Var.a(new rt(context, v0, etb.v0(etb.F8, atbVar)), 44, new ao3(ho3Var, b2));
                                        String str = ho3Var.L;
                                        if (str == null) {
                                            str = w8c.B0();
                                        }
                                        if (str == null) {
                                            str = gac.i();
                                        }
                                        gn3 gn3Var2 = new gn3(w8c.z0(w8c.E0(str, null, null)), 0L, null, false);
                                        gn3Var2.e = str;
                                        gn3Var2.f = R.drawable.outline_ai_translate2;
                                        go3 go3Var = new go3(ho3Var.h, gn3Var2, v0, dVar.a.R, false);
                                        String M02 = ue6.M0(2131754959, null);
                                        String a = gn3Var2.a();
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                                        boolean isEmpty = TextUtils.isEmpty(a);
                                        TextView textView = go3Var.a;
                                        if (!isEmpty) {
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            int length = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) a);
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(etb.p1(0.5f, textView.getCurrentTextColor())), length, spannableStringBuilder.length(), 33);
                                        }
                                        textView.setText(spannableStringBuilder);
                                        ny4Var.a(go3Var, 44, null);
                                        go3Var.setOnClickListener(new nd2(ho3Var, str, gn3Var2, v0, ny4Var, (byte) 1));
                                        ArrayList c = ho3Var.H.c();
                                        c.add(gn3Var);
                                        int size = c.size();
                                        int i2 = 0;
                                        while (i2 < size) {
                                            Object obj = c.get(i2);
                                            i2++;
                                            gn3 gn3Var3 = (gn3) obj;
                                            ny4Var.a(new go3(ho3Var.h, gn3Var3, v0, dVar.a.R, gn3Var3 == ho3Var.K && ho3Var.J != null), 44, new bi3(ho3Var, gn3Var3, (byte) 16));
                                        }
                                        xo3 xo3Var = ho3Var.w;
                                        xo3Var.H0 = ny4Var;
                                        xo3Var.addView(ny4Var, new FrameLayout.LayoutParams(-1, -1));
                                        xo3Var.invalidate();
                                        ny4Var.setFocusableInTouchMode(true);
                                        ny4Var.setOnKeyListener(new qy1(ny4Var, (byte) 2));
                                        ny4Var.requestFocus();
                                        ny4Var.R = new ao3(ho3Var, (byte) 4);
                                        ny4Var.g();
                                    }
                                } else {
                                    int i3 = 44;
                                    if (i == 3) {
                                        if (ho3Var.r == 1) {
                                            ho3Var.w();
                                        }
                                        d dVar2 = ho3Var.f;
                                        vta vtaVar = new vta();
                                        ov1 ov1Var = dVar2.a.E3;
                                        if (ov1Var != null) {
                                            ov1Var.presentFragment(vtaVar);
                                        }
                                    } else if (i == 4) {
                                        ho3Var.w.a();
                                        Context context2 = ho3Var.h;
                                        atb atbVar2 = ho3Var.n;
                                        ny4 ny4Var2 = new ny4(context2, this.d, atbVar2, new zn3(ho3Var, b2));
                                        ny4Var2.c0 = true;
                                        ny4Var2.n = gl.M(316.0f);
                                        ny4Var2.M = gl.M(200.0f);
                                        ny4Var2.b0 = true;
                                        ny4Var2.L = 0;
                                        int v02 = etb.v0(etb.G6, atbVar2);
                                        boolean y = DictationAsr.y();
                                        ny4Var2.a(new k7(ho3Var.h, ue6.M0(2131744977, null), null, v02, y), 44, new nn3((byte) 1));
                                        String[] I = DictationAsr.I();
                                        int length2 = I.length;
                                        int i4 = 0;
                                        while (i4 < length2) {
                                            String str2 = I[i4];
                                            boolean z2 = (y || !DictationAsr.A(str2)) ? false : z;
                                            sn3 N = DictationAsr.N(str2);
                                            if (N != null) {
                                                strArr = N.d(str2);
                                                b = 0;
                                            } else {
                                                b = 0;
                                                strArr = new String[0];
                                            }
                                            int length3 = strArr.length;
                                            Context context3 = ho3Var.h;
                                            if (length3 < 2) {
                                                ny4Var2.a(new k7(context3, ho3.t(str2), null, v02, z2), i3, new bo3(ho3Var, str2, b));
                                                runnable = runnable2;
                                            } else {
                                                k7 k7Var = new k7(context3, ho3.t(str2), ho3.S(DictationAsr.j0(N, str2)), v02, z2);
                                                ny4Var2.a(k7Var, 54, runnable2);
                                                runnable = runnable2;
                                                k7Var.setOnClickListener(new co3(ho3Var, N, str2, strArr, v02, z2, ny4Var2));
                                            }
                                            i4++;
                                            runnable2 = runnable;
                                            i3 = 44;
                                            z = true;
                                        }
                                        xo3 xo3Var2 = ho3Var.w;
                                        xo3Var2.H0 = ny4Var2;
                                        xo3Var2.addView(ny4Var2, new FrameLayout.LayoutParams(-1, -1));
                                        xo3Var2.invalidate();
                                        ny4Var2.setFocusableInTouchMode(true);
                                        ny4Var2.setOnKeyListener(new qy1(ny4Var2, (byte) 1));
                                        ny4Var2.requestFocus();
                                        ny4Var2.R = new ao3(ho3Var, (byte) 1);
                                        ny4Var2.g();
                                    } else {
                                        String str3 = ho3Var.J;
                                        if (str3 != null && ho3Var.r == 3) {
                                            ho3Var.J = null;
                                            ho3Var.y(str3);
                                            ho3Var.K = gn3Var;
                                            ho3Var.w.setRevert(false);
                                            ho3Var.w.e(gn3Var.a(), false);
                                        }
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
            str2 = et2.m(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = et2.m(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        int i = etb.d6;
        atb atbVar = this.b;
        this.i0 = gl.B(etb.v0(i, atbVar)) < 0.5f;
        int v0 = etb.v0(etb.G6, atbVar);
        this.j0 = v0;
        this.k0 = v0;
        this.s.u(v0);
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
        this.E.setColor(etb.p1(0.14f, this.j0));
        Paint paint = this.y;
        paint.setColor(16777216);
        paint.setShadowLayer(gl.M(8.0f), 0.0f, gl.M(2.0f), this.i0 ? 1426063360 : 570425344);
        ul0 ul0Var = this.I;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.J;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        ul0 ul0Var3 = this.K;
        if (ul0Var3 != null) {
            ul0Var3.updateColors();
        }
        ul0 ul0Var4 = this.L;
        if (ul0Var4 != null) {
            ul0Var4.updateColors();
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

    public void setGearGlass(ul0 ul0Var) {
        this.L = ul0Var;
        if (ul0Var != null) {
            ul0Var.s(gl.M(18.0f));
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
            gc gcVar = this.e;
            Objects.requireNonNull(gcVar);
            gl.e3(new fc(gcVar, (byte) 1), 160L);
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
            gc gcVar = this.e;
            Objects.requireNonNull(gcVar);
            gl.e3(new fc(gcVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || drawable == this.s || drawable == this.x0 || super.verifyDrawable(drawable);
    }
}
