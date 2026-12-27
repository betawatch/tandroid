// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z6b extends FrameLayout {
    public w6b A0;
    public float H;
    public final boolean I;
    public String J;
    public boolean K;
    public final xs3 L;
    public final vk2 M;
    public final TextPaint N;
    public final Paint O;
    public final Paint P;
    public final TextPaint Q;
    public final TextPaint R;
    public final hs4 S;
    public final String T;
    public final String U;
    public final String V;
    public String W;
    public final String a;
    public final RectF a0;
    public String b;
    public final RectF b0;
    public Drawable c;
    private final Path c0;
    public String d;
    public final go d0;
    public k24 e;
    public final go e0;
    public final go f;
    public final go f0;
    public final go g0;
    public k24 h;
    private final Path h0;
    public final PathMeasure i0;
    private final Path j0;
    public final Paint k0;
    public long l0;
    public final o71 m0;
    public k24 n;
    public float n0;
    public long o0;
    public boolean p0;
    public boolean q0;
    public final TextPaint r;
    public boolean r0;
    public int s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public float w0;
    public float x;
    public final String[] x0;
    public float y;
    public final View y0;
    public oma z0;

    public z6b(Context context, String str, String str2, boolean z, boolean z2) {
        super(context);
        Paint paint = new Paint(1);
        c93 c93Var = c93.h;
        this.f = new go(this, 0L, 400L, c93Var);
        this.r = new TextPaint(1);
        this.s = -1;
        TextPaint textPaint = new TextPaint(1);
        this.N = textPaint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        this.P = new Paint(1);
        TextPaint textPaint2 = new TextPaint(1);
        this.Q = textPaint2;
        this.R = new TextPaint(1);
        hs4 hs4Var = new hs4(this, (byte) 2);
        this.S = hs4Var;
        go goVar = new go(this, 0L, 320L, c93Var);
        String M0 = oo6.M0(2131744782, null);
        this.T = M0;
        this.U = oo6.M0(2131744738, null);
        this.V = oo6.M0(2131744725, null);
        this.W = M0;
        this.a0 = new RectF();
        this.b0 = new RectF();
        this.c0 = new Path();
        go goVar2 = new go(this, 0L, 300L, c93Var);
        this.d0 = goVar2;
        go goVar3 = new go(this, 0L, 420L, c93Var);
        this.e0 = goVar3;
        go goVar4 = new go(this, 0L, 420L, c93Var);
        this.f0 = goVar4;
        this.g0 = new go(this, 0L, 380L, c93Var);
        this.h0 = new Path();
        this.i0 = new PathMeasure();
        this.j0 = new Path();
        this.k0 = new Paint(1);
        this.m0 = new o71(this);
        setWillNotDraw(false);
        this.a = str;
        this.b = str2;
        this.I = z;
        this.K = z2;
        xs3 j0 = str != null ? DictationAsr.j0(str) : null;
        this.L = j0;
        String[] d = j0 != null ? j0.d(str) : new String[0];
        this.x0 = d;
        if (d.length > 1) {
            View view = new View(context);
            this.y0 = view;
            addView(view, new FrameLayout.LayoutParams(0, 0));
            this.b = mt3.R(DictationAsr.M0(j0, str));
            wr1.r(paint, Paint.Style.STROKE, 1.66f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        textPaint.setTextSize(an.M(16.0f));
        g();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(an.O(2.0f));
        textPaint2.setTextSize(an.M(14.0f));
        hs4Var.w(an.M(14.0f));
        hs4Var.m(0.3f, 400L, 6.0f, c93Var);
        hs4Var.B = 0.2f;
        hs4Var.K = true;
        hs4Var.b = oo6.a0 ? 5 : 3;
        textPaint2.setTypeface(an.o());
        vk2 vk2Var = new vk2(26, null, context);
        this.M = vk2Var;
        vk2Var.setDrawUnchecked(false);
        vk2Var.b(-1, -1, fqd.xi);
        vk2Var.setDrawBackgroundAsArc(-1);
        addView(vk2Var, hyg.d(26, 26.0f, (oo6.a0 ? 3 : 5) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        vk2Var.setImportantForAccessibility(2);
        View view2 = this.y0;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        setFocusable(true);
        f();
        goVar2.f(true, this.w0);
        float f = 1.0f;
        goVar.f(true, this.p0 ? 0.0f : 1.0f);
        goVar3.f(true, d() ? 0.0f : 1.0f);
        if (!this.r0 && !e() && (d() || !this.v0)) {
            f = 0.0f;
        }
        goVar4.f(true, f);
    }

    public final float a() {
        float M = an.M(16.0f);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(M);
        this.R.setTextSize(an.M(14.0f));
        float measureText = textPaint.measureText(this.b);
        if (getWidth() > 0) {
            String str = this.T;
            TextPaint textPaint2 = this.Q;
            float width = (((((getWidth() - an.M(21.0f)) - (this.h != null ? an.M(26.0f) : 0)) - (this.y0 != null ? an.M(18.0f) : 0)) - an.M(21.0f)) - (Math.max(Math.max(textPaint2.measureText(str), textPaint2.measureText(this.V)), textPaint2.measureText(this.U)) + an.M(28.0f))) - an.M(17.0f);
            if (measureText > width && width > 0.0f) {
                textPaint.setTextSize(Math.max(0.6f, width / measureText) * an.M(16.0f));
                return textPaint.measureText(this.b);
            }
        }
        return measureText;
    }

    public final void b() {
        xs3 xs3Var = this.L;
        float M = an.M(xs3Var == null ? 50.0f : 64.0f);
        float M2 = an.M(16.0f);
        TextPaint textPaint = this.r;
        textPaint.setTextSize(M2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (xs3Var == null) {
            float f = fontMetrics.descent;
            float f2 = fontMetrics.ascent;
            this.y = ((M - (f - f2)) / 2.0f) - f2;
            this.x = M / 2.0f;
            return;
        }
        hs4 hs4Var = this.S;
        hs4Var.a.getFontMetricsInt();
        int C = g09.C(5.5f, an.M(21.5f), an.M(43.0f) - an.M(12.0f));
        if (this.s < 0) {
            this.s = new StaticLayout("0", hs4Var.a, an.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineBaseline(0);
            Rect rect = new Rect();
            textPaint.getTextBounds("H", 0, 1, rect);
            this.w = -rect.top;
        }
        float f3 = ((M - ((r0 + C) + this.s)) / 2.0f) + this.w;
        this.y = f3;
        this.x = jl4.x(fontMetrics.ascent, fontMetrics.descent, 2.0f, f3);
        this.H = f3 + C;
    }

    public final void c() {
        if (this.r0) {
            return;
        }
        if (this.p0) {
            if (this.s0) {
                this.t0 = true;
                xs3 J0 = DictationAsr.J0(this.a);
                if (J0 != null && DictationAsr.N(J0)) {
                    DictationAsr.F(J0, true);
                    Context context = a.b;
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                }
            }
        } else if (this.q0) {
            String str = this.a;
            DictationAsr.f0(str);
            if (DictationAsr.M()) {
                DictationAsr.C0(str);
            } else {
                DictationAsr.E0(str, true);
            }
        } else {
            DictationAsr.E(this.L, this.a);
        }
        w6b w6bVar = this.A0;
        if (w6bVar != null) {
            w6bVar.run();
        } else {
            f();
        }
    }

    public final boolean d() {
        return !this.p0 || this.s0 || this.r0 || e();
    }

    public final boolean e() {
        return this.l0 != 0 && SystemClock.uptimeMillis() - this.l0 < 1800;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        boolean z4;
        xs3 xs3Var;
        String str;
        boolean z5;
        xs3 xs3Var2;
        if (this.y0 != null) {
            String R = mt3.R(DictationAsr.M0(this.L, this.a));
            if (!R.equals(this.b)) {
                this.b = R;
                g();
                requestLayout();
                invalidate();
            }
        }
        boolean z6 = this.r0;
        boolean z7 = this.p0;
        if (this.L == null) {
            this.p0 = true;
            this.q0 = true;
            this.u0 = DictationAsr.M();
        } else {
            String str2 = this.a;
            xs3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                xs3 xs3Var3 = k0[i];
                if (xs3Var3.c(str2) && DictationAsr.N(xs3Var3)) {
                    z = true;
                    break;
                }
                i++;
            }
            this.q0 = z;
            String str3 = this.a;
            if (str3 != null) {
                xs3[] k02 = DictationAsr.k0();
                int length2 = k02.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    xs3 xs3Var4 = k02[i2];
                    if (!xs3Var4.c(str3) || !DictationAsr.N(xs3Var4)) {
                        i2++;
                    } else if (wp7.g1().getBoolean("tinyasr_user_lang_".concat(str3), false)) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
            this.p0 = z2;
            this.u0 = z2 && !DictationAsr.M() && DictationAsr.Q(this.a);
        }
        if (this.L != null) {
            boolean z8 = this.t0;
            String str4 = this.a;
            if (z8) {
                for (xs3 xs3Var5 : DictationAsr.k0()) {
                    if (xs3Var5.c(str4) && DictationAsr.O(xs3Var5)) {
                        if (this.p0 || this.t0) {
                            z3 = true;
                            this.r0 = z3;
                            this.s0 = (this.p0 || z3 || DictationAsr.J0(this.a) == null) ? false : true;
                            if (d() && !this.r0) {
                                this.W = !this.p0 ? this.V : this.q0 ? this.U : this.T;
                            }
                            this.J = (this.I || (xs3Var2 = this.L) == null || xs3Var2.e <= 0) ? null : an.j0(this.L.e, false, false);
                            if (this.L == null) {
                                boolean z9 = this.t0;
                                String str5 = this.a;
                                if (z9) {
                                    f = 0.0f;
                                    for (xs3 xs3Var6 : DictationAsr.k0()) {
                                        if (xs3Var6.c(str5) && DictationAsr.O(xs3Var6)) {
                                            f = Math.max(f, xs3Var6.n);
                                        }
                                    }
                                } else {
                                    f = DictationAsr.K0(str5);
                                }
                            } else {
                                f = 0.0f;
                            }
                            this.w0 = f;
                            if (z6 && !this.r0 && this.p0 && isAttachedToWindow()) {
                                this.l0 = SystemClock.uptimeMillis();
                                postDelayed(new xia(this, (byte) 26), 1820L);
                            }
                            z4 = this.r0;
                            if (z4) {
                                this.l0 = 0L;
                            }
                            if (z7 && !this.p0 && !z4) {
                                this.l0 = 0L;
                                this.v0 = false;
                                this.g0.f(true, 0.0f);
                                this.f0.f(true, 0.0f);
                            }
                            if (!this.r0 || e()) {
                                this.v0 = true;
                            } else if (d()) {
                                this.v0 = false;
                            }
                            this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                            xs3Var = this.L;
                            if (xs3Var != null) {
                                if (this.r0) {
                                    str = oo6.a0(null, null, 2131744771, Integer.valueOf(Math.round(this.w0 * 100.0f)));
                                } else if (this.p0 || this.q0) {
                                    str = oo6.M0(2131744772, null);
                                } else if (xs3Var.e > 0) {
                                    str = an.j0(this.L.e, false, false);
                                }
                                hs4 hs4Var = this.S;
                                if (str == null) {
                                    str = "";
                                }
                                hs4Var.t(str, (isAttachedToWindow() || oo6.a0) ? false : true, true);
                                if (z6 && !this.r0 && this.p0 && isAttachedToWindow() && an.E1()) {
                                    announceForAccessibility(oo6.a0(null, null, 2131744796, this.b));
                                }
                                z5 = this.p0;
                                if (z5 != (getBackground() != null)) {
                                    setBackground(z5 ? fqd.L0(false) : null);
                                }
                                invalidate();
                            }
                            str = null;
                            hs4 hs4Var2 = this.S;
                            if (str == null) {
                            }
                            hs4Var2.t(str, (isAttachedToWindow() || oo6.a0) ? false : true, true);
                            if (z6) {
                                announceForAccessibility(oo6.a0(null, null, 2131744796, this.b));
                            }
                            z5 = this.p0;
                            if (z5 != (getBackground() != null)) {
                            }
                            invalidate();
                        }
                        z3 = false;
                        this.r0 = z3;
                        this.s0 = (this.p0 || z3 || DictationAsr.J0(this.a) == null) ? false : true;
                        if (d()) {
                            this.W = !this.p0 ? this.V : this.q0 ? this.U : this.T;
                        }
                        this.J = (this.I || (xs3Var2 = this.L) == null || xs3Var2.e <= 0) ? null : an.j0(this.L.e, false, false);
                        if (this.L == null) {
                        }
                        this.w0 = f;
                        if (z6) {
                            this.l0 = SystemClock.uptimeMillis();
                            postDelayed(new xia(this, (byte) 26), 1820L);
                        }
                        z4 = this.r0;
                        if (z4) {
                        }
                        if (z7) {
                            this.l0 = 0L;
                            this.v0 = false;
                            this.g0.f(true, 0.0f);
                            this.f0.f(true, 0.0f);
                        }
                        if (this.r0) {
                        }
                        this.v0 = true;
                        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                        xs3Var = this.L;
                        if (xs3Var != null) {
                        }
                        str = null;
                        hs4 hs4Var22 = this.S;
                        if (str == null) {
                        }
                        hs4Var22.t(str, (isAttachedToWindow() || oo6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.p0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            } else if (str4 != null) {
                for (xs3 xs3Var7 : DictationAsr.k0()) {
                    if (xs3Var7.c(str4) && DictationAsr.O(xs3Var7)) {
                        synchronized (xs3Var7.p) {
                            if (xs3Var7.p.contains(str4)) {
                            }
                        }
                        if (this.p0) {
                        }
                        z3 = true;
                        this.r0 = z3;
                        this.s0 = (this.p0 || z3 || DictationAsr.J0(this.a) == null) ? false : true;
                        if (d()) {
                        }
                        this.J = (this.I || (xs3Var2 = this.L) == null || xs3Var2.e <= 0) ? null : an.j0(this.L.e, false, false);
                        if (this.L == null) {
                        }
                        this.w0 = f;
                        if (z6) {
                        }
                        z4 = this.r0;
                        if (z4) {
                        }
                        if (z7) {
                        }
                        if (this.r0) {
                        }
                        this.v0 = true;
                        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
                        xs3Var = this.L;
                        if (xs3Var != null) {
                        }
                        str = null;
                        hs4 hs4Var222 = this.S;
                        if (str == null) {
                        }
                        hs4Var222.t(str, (isAttachedToWindow() || oo6.a0) ? false : true, true);
                        if (z6) {
                        }
                        z5 = this.p0;
                        if (z5 != (getBackground() != null)) {
                        }
                        invalidate();
                    }
                }
            }
        }
        this.t0 = false;
        z3 = false;
        this.r0 = z3;
        this.s0 = (this.p0 || z3 || DictationAsr.J0(this.a) == null) ? false : true;
        if (d()) {
        }
        this.J = (this.I || (xs3Var2 = this.L) == null || xs3Var2.e <= 0) ? null : an.j0(this.L.e, false, false);
        if (this.L == null) {
        }
        this.w0 = f;
        if (z6) {
        }
        z4 = this.r0;
        if (z4) {
        }
        if (z7) {
        }
        if (this.r0) {
        }
        this.v0 = true;
        this.M.a(this.u0, (isAttachedToWindow() || e()) ? false : true);
        xs3Var = this.L;
        if (xs3Var != null) {
        }
        str = null;
        hs4 hs4Var2222 = this.S;
        if (str == null) {
        }
        hs4Var2222.t(str, (isAttachedToWindow() || oo6.a0) ? false : true, true);
        if (z6) {
        }
        z5 = this.p0;
        if (z5 != (getBackground() != null)) {
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        String str;
        k24 k24Var;
        xs3 xs3Var = this.L;
        if (xs3Var != null) {
            View view = this.y0;
            String str2 = this.a;
            if (view != null) {
                str2 = DictationAsr.M0(xs3Var, str2);
            }
            c93 c93Var = mt3.M0;
            if (str2 != null) {
                String[] split = str2.replace('_', '-').split("-");
                String str3 = null;
                for (int i = 1; i < split.length && str3 == null; i++) {
                    String str4 = split[i];
                    if (str4.length() == 2 && Character.isLetter(str4.charAt(0)) && Character.isLetter(str4.charAt(1))) {
                        str3 = str4.toUpperCase(Locale.ROOT);
                    } else if ("gulf".equalsIgnoreCase(str4)) {
                        str3 = "AE";
                    } else if ("levantine".equalsIgnoreCase(str4)) {
                        str3 = "LB";
                    }
                }
                if (str3 == null) {
                    str3 = (String) mt3.N0.get(split[0].toLowerCase(Locale.ROOT));
                }
                if (str3 != null) {
                    str = oo6.E0(str3);
                    if (str == null && str.equals(this.d)) {
                        return;
                    }
                    this.d = str;
                    if (str == null) {
                        k24Var = o24.g(str);
                        o24.k(str);
                    } else {
                        k24Var = null;
                    }
                    if (this.h == null && k24Var != null && !k24Var.a()) {
                        this.n = k24Var;
                        o24.k(str);
                        invalidate();
                        return;
                    }
                    if (this.h != null && k24Var != null && isAttachedToWindow()) {
                        this.e = this.h;
                        this.f.f(true, 0.0f);
                    }
                    this.h = k24Var;
                    this.n = null;
                }
            }
        }
        str = null;
        if (str == null) {
        }
        this.d = str;
        if (str == null) {
        }
        if (this.h == null) {
        }
        if (this.h != null) {
            this.e = this.h;
            this.f.f(true, 0.0f);
        }
        this.h = k24Var;
        this.n = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x048d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        TextPaint textPaint;
        float f;
        float f2;
        boolean z;
        float f3;
        float M;
        float e;
        float f4;
        float f5;
        float M2;
        float f6;
        float f7;
        int i;
        boolean z2 = oo6.a0;
        int v0 = fqd.v0(null, fqd.xi, false);
        float M3 = an.M(this.L == null ? 25.0f : 32.0f);
        b();
        int i2 = fqd.A6;
        int v02 = fqd.v0(null, i2, false);
        TextPaint textPaint2 = this.N;
        textPaint2.setColor(v02);
        int v03 = fqd.v0(null, fqd.t6, false);
        TextPaint textPaint3 = this.R;
        textPaint3.setColor(v03);
        float a = a();
        float f8 = this.x;
        float textSize = ((textPaint2.getTextSize() * (this.y - f8)) / an.M(16.0f)) + f8;
        int M4 = this.h != null ? an.M(26.0f) : 0;
        k24 k24Var = this.n;
        go goVar = this.f;
        if (k24Var != null) {
            if (!k24Var.a()) {
                textPaint = textPaint2;
                postInvalidateDelayed(50L);
                if (this.h == null) {
                    int M5 = an.M(20.0f);
                    int z3 = z2 ? cz6.z(21.0f, getWidth(), M5) : an.M(21.0f);
                    float f9 = M5 / 2.0f;
                    int round = Math.round(this.x - f9);
                    f = M3;
                    f2 = a;
                    if (this.e != null) {
                        f6 = 1.0f;
                        f7 = goVar.f(false, 1.0f);
                    } else {
                        f6 = 1.0f;
                        f7 = 1.0f;
                    }
                    float f10 = f6;
                    if (this.e == null || f7 >= f10) {
                        z = z2;
                        i = M5;
                        this.e = null;
                    } else {
                        canvas.save();
                        float f11 = f10 - f7;
                        z = z2;
                        canvas.scale(f11, f11, z3 + f9, round + f9);
                        i = M5;
                        this.e.setBounds(z3, round, z3 + M5, round + i);
                        this.e.setAlpha((int) (f11 * 255.0f));
                        this.e.draw(canvas);
                        this.e.setAlpha(q28.d4);
                        canvas.restore();
                    }
                    canvas.save();
                    canvas.scale(f7, f7, z3 + f9, round + f9);
                    this.h.setBounds(z3, round, z3 + i, round + i);
                    this.h.setAlpha((int) (f7 * 255.0f));
                    this.h.draw(canvas);
                    this.h.setAlpha(q28.d4);
                    canvas.restore();
                    if (!this.h.a()) {
                        postInvalidateDelayed(100L);
                    }
                } else {
                    f = M3;
                    f2 = a;
                    z = z2;
                }
                canvas.drawText(this.b, !z ? cz6.z(21.0f, getWidth(), M4) - f2 : an.M(21.0f) + M4, textSize, textPaint);
                if (this.y0 != null) {
                    Drawable drawable = this.c;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                        this.c = drawable;
                    }
                    drawable.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, i2, false), PorterDuff.Mode.MULTIPLY));
                    float z4 = z ? (cz6.z(21.0f, getWidth(), M4) - f2) - an.M(11.0f) : an.M(21.0f) + M4 + f2 + an.M(11.0f);
                    int M6 = an.M(16.0f);
                    float f12 = M6 / 2.0f;
                    float f13 = z4 - f12;
                    this.c.setBounds(Math.round(f13), Math.round(this.x - f12), Math.round(f13) + M6, Math.round(this.x - f12) + M6);
                    this.c.draw(canvas);
                }
                float M7 = an.M(!d() ? 130.0f : 64.0f);
                int color = textPaint3.getColor();
                hs4 hs4Var = this.S;
                hs4Var.u(color);
                int floor = (int) Math.floor(this.H);
                if (z) {
                    f3 = 21.0f;
                    M = an.M(21.0f);
                } else {
                    M = M7;
                    f3 = 21.0f;
                }
                float f14 = floor;
                hs4Var.o(M, f14, !z ? getWidth() - an.M(f3) : getWidth() - M7, an.M(24.0f) + floor);
                canvas.save();
                canvas.translate(0.0f, this.H - f14);
                hs4Var.draw(canvas);
                canvas.restore();
                e = this.e0.e(!d());
                float e2 = this.f0.e(!this.r0 || e() || (!d() && this.v0));
                float f15 = this.d0.f(false, this.w0);
                float e3 = this.g0.e(this.l0 == 0);
                this.M.setAlpha(e);
                if (e >= 1.0f) {
                    String str = this.W;
                    TextPaint textPaint4 = this.Q;
                    float measureText = textPaint4.measureText(str);
                    float M8 = an.M(30.0f);
                    float V1 = an.V1(an.M(28.0f) + measureText, M8, e2);
                    float M9 = z ? an.M(17.0f) + V1 : getWidth() - an.M(17.0f);
                    float f16 = M8 / 2.0f;
                    RectF rectF = this.b0;
                    rectF.set(M9 - V1, f - f16, M9, f + f16);
                    float f17 = 1.0f - (e * e);
                    float a2 = this.m0.a(0.08f) * (1.0f - e);
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    int q1 = fqd.q1(f17, v0);
                    Paint paint = this.P;
                    paint.setColor(q1);
                    canvas.drawRoundRect(rectF, f16, f16, paint);
                    int v04 = fqd.v0(null, fqd.Bi, false);
                    canvas.save();
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF, f16, f16, Path.Direction.CW);
                    canvas.clipPath(this.c0);
                    float M10 = an.M(16.0f);
                    if (e2 < 1.0f) {
                        textPaint4.setColor(fqd.q1((1.0f - e2) * f17, v04));
                        canvas.save();
                        canvas.translate(0.0f, (-e2) * M10);
                        canvas.scale(1.0f, 1.0f - (0.4f * e2), rectF.centerX(), rectF.centerY());
                        canvas.drawText(this.W, rectF.centerX() - (measureText / 2.0f), rectF.centerY() + an.M(5.0f), textPaint4);
                        canvas.restore();
                    }
                    if (e2 > 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (this.o0 != 0) {
                            this.n0 = (((uptimeMillis - r13) * 0.36f) + this.n0) % 360.0f;
                        }
                        this.o0 = uptimeMillis;
                        float M11 = an.M(8.0f);
                        float z5 = jl4.z(1.0f, e2, M10, rectF.centerY());
                        float centerX = rectF.centerX() - M11;
                        float f18 = z5 - M11;
                        float centerX2 = rectF.centerX() + M11;
                        float f19 = z5 + M11;
                        RectF rectF2 = this.a0;
                        rectF2.set(centerX, f18, centerX2, f19);
                        if (e3 < 1.0f) {
                            canvas.save();
                            float f20 = 1.0f - (e3 * 0.5f);
                            canvas.scale(f20, f20, rectF2.centerX(), rectF2.centerY());
                            int q12 = fqd.q1((1.0f - e3) * e2 * f17, v04);
                            Paint paint2 = this.O;
                            paint2.setColor(q12);
                            canvas.drawArc(rectF2, this.n0 - 90.0f, Math.max(0.1f, Math.min(0.9f, f15)) * 360.0f, false, paint2);
                            canvas.restore();
                        }
                        if (e3 > 0.0f) {
                            float centerX3 = rectF.centerX();
                            float centerY = rectF.centerY();
                            this.h0.rewind();
                            this.h0.moveTo(centerX3 - an.M(5.5f), an.M(0.5f) + centerY);
                            this.h0.lineTo(centerX3 - an.M(1.75f), an.M(4.25f) + centerY);
                            this.h0.lineTo(centerX3 + an.M(5.75f), centerY - an.M(3.75f));
                            Path path = this.h0;
                            PathMeasure pathMeasure = this.i0;
                            pathMeasure.setPath(path, false);
                            this.j0.rewind();
                            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * e3, this.j0, true);
                            Paint.Style style = Paint.Style.STROKE;
                            Paint paint3 = this.k0;
                            wr1.r(paint3, style, 2.33f);
                            paint3.setStrokeCap(Paint.Cap.ROUND);
                            paint3.setStrokeJoin(Paint.Join.ROUND);
                            paint3.setColor(fqd.q1(f17, v04));
                            canvas.drawPath(this.j0, paint3);
                        }
                    }
                    canvas.restore();
                    canvas.restore();
                    f4 = 0.0f;
                    if (e2 > 0.0f || e > 0.0f || e3 > 0.0f) {
                        invalidate();
                    }
                } else {
                    f4 = 0.0f;
                    this.o0 = 0L;
                }
                if (this.K) {
                    return;
                }
                if (z) {
                    M2 = f4;
                    f5 = 21.0f;
                } else {
                    f5 = 21.0f;
                    M2 = an.M(21.0f);
                }
                float height = getHeight() - 1;
                int width = getWidth();
                if (z) {
                    width -= an.M(f5);
                }
                canvas.drawLine(M2, height, width, getHeight() - 1, fqd.h0);
                return;
            }
            this.e = this.h;
            goVar.f(true, 0.0f);
            this.h = this.n;
            this.n = null;
        }
        textPaint = textPaint2;
        if (this.h == null) {
        }
        canvas.drawText(this.b, !z ? cz6.z(21.0f, getWidth(), M4) - f2 : an.M(21.0f) + M4, textSize, textPaint);
        if (this.y0 != null) {
        }
        float M72 = an.M(!d() ? 130.0f : 64.0f);
        int color2 = textPaint3.getColor();
        hs4 hs4Var2 = this.S;
        hs4Var2.u(color2);
        int floor2 = (int) Math.floor(this.H);
        if (z) {
        }
        float f142 = floor2;
        hs4Var2.o(M, f142, !z ? getWidth() - an.M(f3) : getWidth() - M72, an.M(24.0f) + floor2);
        canvas.save();
        canvas.translate(0.0f, this.H - f142);
        hs4Var2.draw(canvas);
        canvas.restore();
        e = this.e0.e(!d());
        float e22 = this.f0.e(!this.r0 || e() || (!d() && this.v0));
        float f152 = this.d0.f(false, this.w0);
        float e32 = this.g0.e(this.l0 == 0);
        this.M.setAlpha(e);
        if (e >= 1.0f) {
        }
        if (this.K) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder(this.b);
        if (this.J != null && !this.q0) {
            sb.append(", ");
            sb.append(this.J);
        }
        boolean z = false;
        if (this.r0) {
            sb.append(", ");
            sb.append(oo6.a0(null, null, 2131744795, Integer.valueOf(Math.round(this.w0 * 100.0f))));
        } else if (!this.p0) {
            sb.append(", ");
            sb.append(oo6.M0(this.q0 ? 2131744772 : 2131744794, null));
        } else if (this.s0) {
            sb.append(", ");
            sb.append(oo6.M0(2131744793, null));
        }
        accessibilityNodeInfo.setText(sb);
        accessibilityNodeInfo.setClassName(this.p0 ? "android.widget.CheckBox" : "android.widget.Button");
        accessibilityNodeInfo.setCheckable(this.p0);
        if (this.p0 && this.u0) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        if (!this.p0 && !this.r0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, this.q0 ? this.U : this.T));
        }
        if (this.s0) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_update, this.V));
        }
        if (this.y0 == null || this.z0 == null) {
            return;
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_speech_variants, oo6.M0(2131744792, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.y0;
        if (view != null) {
            b();
            int a = (int) (a() + an.M(18.0f));
            int M2 = an.M(34.0f);
            int round = Math.round(this.x - (M2 / 2.0f));
            if (oo6.a0) {
                M = ((getWidth() - an.M(21.0f)) - (this.h != null ? an.M(26.0f) : 0)) - a;
            } else {
                M = an.M(21.0f) + (this.h != null ? an.M(26.0f) : 0);
            }
            view.layout(M - an.M(6.0f), round, an.M(6.0f) + M + a, M2 + round);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.L == null ? 50.0f : 64.0f) + (this.K ? 1 : 0), TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r0 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
    
        if (r2.i != false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        o71 o71Var = this.m0;
        if (action == 1) {
            float x = motionEvent.getX();
            if (this.y0 != null && this.z0 != null && x >= r5.getLeft() - an.M(8.0f)) {
                if (x <= an.M(8.0f) + r5.getRight() && !o71Var.i) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                    this.z0.run();
                    return true;
                }
            }
        }
        RectF rectF = this.b0;
        if (action == 0) {
            boolean z = d() && !this.r0 && rectF.contains(motionEvent.getX(), motionEvent.getY());
            o71Var.c(z);
        } else {
            if (action != 2) {
                if (action == 1 || action == 3) {
                    boolean z2 = o71Var.i;
                    o71Var.c(false);
                    if (z2) {
                        if (action == 1) {
                            performHapticFeedback(3);
                            c();
                            return true;
                        }
                    }
                }
                return o71Var.i || super.onTouchEvent(motionEvent);
            }
            if (o71Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                o71Var.c(false);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        oma omaVar;
        if (i == R.id.acc_action_speech_update && this.s0) {
            c();
            return true;
        }
        if (i != R.id.acc_action_speech_variants || this.y0 == null || (omaVar = this.z0) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        omaVar.run();
        return true;
    }
}
