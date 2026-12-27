// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class z12 extends View implements x66 {
    public ValueAnimator A0;
    public final RectF B0;
    public final hp H;
    public final go I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public Drawable M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final Paint R;
    public float S;
    public float T;
    public final hr2[] U;
    public final go V;
    public final p71 W;
    public boolean a;
    public boolean a0;
    public final go b;
    public final fg4 b0;
    public final krd c;
    public boolean c0;
    public int d;
    public float d0;
    public Drawable e;
    public final go e0;
    public Drawable f;
    public final go f0;
    private final Path g0;
    public Drawable h;
    public final Paint h0;
    public final hp i0;
    public float j0;
    public qd k0;
    public final RectF l0;
    public ChatActivityEnterView m0;
    public final nn n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public float r;
    public int r0;
    public float s;
    public boolean s0;
    public final go t0;
    public Drawable u0;
    public eo0 v0;
    public long w;
    public boolean w0;
    public int x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    public z12(int i, krd krdVar, Context context, boolean z) {
        super(context);
        d93 d93Var = d93.h;
        this.b = new go(this, 0L, 260L, d93Var);
        this.I = new go(this, 0L, 320L, d93Var);
        this.J = new Paint(1);
        this.O = -1;
        this.P = -1;
        this.R = new Paint(1);
        this.U = new hr2[1];
        this.V = new go(this, 0L, 420L, d93Var);
        this.W = new p71(this);
        this.b0 = new fg4((byte) 1);
        this.e0 = new go(this, 0L, 420L, d93Var);
        this.f0 = new go(this, 0L, 500L, d93Var);
        this.g0 = new Path();
        Paint paint = new Paint(1);
        this.h0 = paint;
        hp hpVar = new hp(true, true, true);
        this.i0 = hpVar;
        this.j0 = 1.0f;
        this.l0 = new RectF();
        this.t0 = new go(1.0f, this, 0L, 320L, d93Var);
        this.B0 = new RectF();
        this.d = i;
        this.c = krdVar;
        this.K = z;
        hp hpVar2 = new hp(false, false, false);
        this.H = hpVar2;
        hpVar2.w(an.M(15.0f));
        hpVar2.x(an.o());
        hpVar2.u(-1);
        hpVar2.b = 3;
        hpVar2.setCallback(this);
        hpVar2.N = an.q.x;
        this.e = w50.e(context, i);
        this.f = w50.e(context, i);
        this.h = w50.e(context, i);
        this.n = new nn(an.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        hpVar.setCallback(this);
        hpVar.u(-1);
        hpVar.w(an.M(12.0f));
        hpVar.x(an.o());
        hpVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.A0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.A0 = ofFloat;
        ofFloat.addUpdateListener(new vu1(this, (byte) 2));
        this.A0.addListener(new k01(this, (byte) 15));
        this.A0.setDuration(180L);
        this.A0.setInterpolator(new OvershootInterpolator());
        this.A0.start();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    @Override // x66
    public final void d(RectF rectF) {
        float circleWidth = getCircleWidth();
        float circleHeight = getCircleHeight();
        float measuredWidth = (getMeasuredWidth() - an.M(4.0f)) - this.S;
        float measuredHeight = (getMeasuredHeight() - an.M(4.0f)) - this.T;
        rectF.set(measuredWidth - circleWidth, measuredHeight - circleHeight, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.L) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-an.M(6.0f), -an.M(6.0f), getWidth(), getHeight(), e38.d4, 31);
        super.draw(canvas);
        float M = an.M(18.0f);
        RectF rectF = this.B0;
        float f = M / 2.0f;
        float M2 = (rectF.left + f) - an.M(6.0f);
        float M3 = (rectF.top + f) - an.M(6.0f);
        canvas.drawCircle(M2, M3, an.M(2.0f) + f, ord.ym);
        canvas.drawCircle(M2, M3, f, this.J);
        if (this.M == null) {
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
            this.M = mutate;
            int i = this.x0;
            this.N = i;
            mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        if (this.N != this.x0) {
            Drawable drawable = this.M;
            int i2 = this.x0;
            this.N = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.M.setBounds((int) (M2 - an.M(8.0f)), (int) (M3 - an.M(8.0f)), (int) (M2 + an.M(8.0f)), (int) (M3 + an.M(8.0f)));
        this.M.draw(canvas);
        canvas.restore();
    }

    @Override // x66
    public final void e(Canvas canvas, float f) {
        float V1;
        float V12;
        float Y1;
        float f2;
        float f3;
        int i = this.Q;
        if (i != 0) {
            Paint paint = this.R;
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(this.Q) * f));
            float f4 = this.V.c;
            float f5 = this.I.c;
            if (this.w0) {
                V1 = an.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - an.M(4.0f), f4) - this.S;
                Y1 = getCircleHeight() * f4;
                V12 = ((getMeasuredHeight() - this.T) - an.M(4.0f)) - (Y1 / 2.0f);
            } else {
                V1 = an.V1(an.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - an.M(4.0f), f4) - this.S, getMeasuredWidth() - an.M(9.0f), f5);
                V12 = an.V1(((getMeasuredHeight() - this.T) - an.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - an.M(24.0f), f5);
                Y1 = an.Y1(f5, getCircleHeight(), an.M(32.0f)) * f4;
            }
            float V13 = an.V1(getCircleWidth(), this.H.c() + an.M(this.K ? 20.0f : 22.0f), f5) * f4;
            if (f4 > 0.0f && V13 > 0.0f && Y1 > 0.0f) {
                RectF rectF = an.P;
                float f6 = Y1 / 2.0f;
                rectF.set(V1 - V13, V12 - f6, V1, f6 + V12);
                rectF.inset(-an.M(4.0f), -an.M(4.0f));
                float min = (Math.min(V13, Y1) / 2.0f) + an.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            hp hpVar = this.i0;
            float i2 = (1.0f - f5) * hpVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(hpVar.c() + an.M(9.0f), an.M(18.0f));
                if (this.w0) {
                    f2 = V1 - an.M(50.0f);
                    f3 = (max / 2.0f) + (V12 - (getCircleHeight() / 2.0f));
                } else {
                    float f7 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.S) - f7;
                    float measuredHeight = (getMeasuredHeight() - this.T) - f7;
                    f2 = measuredWidth;
                    f3 = measuredHeight;
                }
                canvas.drawCircle(f2, f3, ((max / 2.0f) + an.M(2.0f)) * i2 * this.j0, paint);
            }
        }
        draw(canvas);
    }

    public boolean f() {
        return true;
    }

    public final void g(int i, boolean z) {
        this.i0.t(i <= 0 ? "" : String.valueOf(i), z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.P;
        return i >= 0 ? i : getMeasuredHeight() - an.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.O;
        return i >= 0 ? i : getMeasuredHeight() - an.M(8.0f);
    }

    public int getFillColor() {
        return ord.u0(ord.Je, this.c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [int, short] */
    public final void h(boolean z) {
        if (this.c0 != z || ((z && Math.abs(this.d0 - (-3.0f)) >= 0.01f) || !this.a0)) {
            this.a0 = true;
            if (!this.c0 && z) {
                this.f0.f(true, 0.0f);
            }
            go goVar = this.e0;
            goVar.f = (int) ((!z || goVar.c < 1.0f) ? 0L : 650L);
            this.c0 = z;
            this.d0 = z ? -3.0f : 1.0f;
            invalidate();
        }
    }

    public final void i(int i, long j, boolean z) {
        if (this.w == j && this.x == i) {
            return;
        }
        this.w = j;
        this.x = i;
        hp hpVar = this.H;
        if (j > 0) {
            hpVar.t(wib.h1(false, "⭐️".concat(qo6.E(j * Math.max(1, i), ',')), this.U), z, true);
        } else {
            hpVar.t("", z, true);
        }
        if (z) {
            invalidate();
        } else {
            this.I.a(this.w > 0);
        }
    }

    public boolean j() {
        return this instanceof v32;
    }

    public final void k() {
        boolean z = this.K;
        krd krdVar = this.c;
        int u0 = z ? -1 : ord.u0(ord.Je, krdVar);
        int u02 = ord.u0(ord.Fl, krdVar);
        int u03 = ord.u0(ord.Nf, krdVar);
        if (u0 != this.x0 || u02 != this.y0 || u03 != this.z0) {
            this.x0 = u0;
            this.y0 = u02;
            this.z0 = u03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(e38.J2, Color.red(u02), Color.green(u02), Color.blue(u02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(u03, mode));
        }
        boolean z2 = this.K;
        Paint paint = this.J;
        if (z2) {
            paint.setColor(ord.u0(ord.Je, krdVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(gr2.p(-1, 75));
        }
    }

    public final int l() {
        getMeasuredHeight();
        return m();
    }

    public final int m() {
        return (int) an.V1(this.S + getCircleWidth() + this.S, an.M(this.K ? 20.0f : 22.0f) + an.M(18.0f) + this.H.d, (this.w > 0 ? 1.0f : 0.0f) * (f() ? 1.0f : 0.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
    
        if ((android.os.SystemClock.uptimeMillis() - r2.H6) < 1200) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03e1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        long j;
        boolean z;
        long j2;
        boolean z2;
        Paint paint;
        int z3;
        int measuredHeight;
        float e;
        float f;
        float V1;
        float V12;
        float Y1;
        int i;
        float f2;
        float f3;
        Paint paint2;
        float f4;
        float i2;
        float measuredWidth;
        float measuredHeight2;
        float f5;
        float f6;
        float f7;
        float f8;
        int i3;
        float f9;
        float f10;
        int i4;
        float f11;
        float f12;
        float f13;
        float sin;
        float sin2;
        ChatActivityEnterView chatActivityEnterView;
        nt3 nt3Var;
        int save = canvas.save();
        if (this.K) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), e38.d4, 31);
        }
        k();
        float O = an.O(3.0f);
        float O2 = an.O(38.0f);
        float O3 = an.O(20.0f);
        hp hpVar = this.H;
        RectF rectF = this.B0;
        rectF.set((getMeasuredWidth() - an.V1(Math.max(O2, hpVar.c() + O3), O2, this.s)) - O, (getMeasuredHeight() - O2) - O, getMeasuredWidth() - O, getMeasuredHeight() - O);
        if (this.k0 != null && this.K && this.w <= 0 && Math.abs(rectF.width() - rectF.height()) < 1.0f) {
            ChatActivityEnterView chatActivityEnterView2 = this.m0;
            if (chatActivityEnterView2 != null) {
                boolean z4 = chatActivityEnterView2.W1 || chatActivityEnterView2.V1 != null || ((nt3Var = chatActivityEnterView2.m1) != null && nt3Var.q());
                if (chatActivityEnterView2.T3 != null || chatActivityEnterView2.W3 != null || (chatActivityEnterView2.c1() && !z4)) {
                    j = 1200;
                    chatActivityEnterView2.H6 = SystemClock.uptimeMillis();
                } else if (chatActivityEnterView2.H6 != 0) {
                    j = 1200;
                }
            }
            j = 1200;
            z = true;
            if (!z || this.k0 == null || (chatActivityEnterView = this.m0) == null || chatActivityEnterView.H6 == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                long uptimeMillis = SystemClock.uptimeMillis() - this.m0.H6;
                if (j - uptimeMillis > 0) {
                    postInvalidateDelayed(1216 - uptimeMillis);
                }
            }
            z2 = this.K;
            paint = this.J;
            if (z2) {
                canvas2.drawRoundRect(rectF, an.M(19.0f), an.M(19.0f), paint);
            }
            if (z) {
                this.k0.c(canvas2, rectF, paint.getColor());
            }
            Drawable drawable = !c() ? this.f : this.e;
            if (this.K) {
                z3 = xr1.z(2, getMeasuredWidth() - (getMeasuredHeight() / 2), drawable);
                measuredHeight = (getMeasuredHeight() - drawable.getIntrinsicHeight()) / 2;
                if (b()) {
                    measuredHeight -= an.M(1.0f);
                } else {
                    z3 += an.M(2.0f);
                }
            } else {
                z3 = Math.round((rectF.right - (rectF.height() / 2.0f)) - (drawable.getIntrinsicWidth() / 2.0f));
                measuredHeight = Math.round(((rectF.height() / 2.0f) + rectF.top) - (drawable.getIntrinsicHeight() / 2.0f));
            }
            float e2 = this.e0.e(this.c0);
            e = this.V.e(f());
            float e3 = (1.0f - this.r) * this.I.e(this.w <= j2 && !this.y);
            float f14 = this.t0.f(false, 1.0f);
            if (e < 1.0f) {
                canvas2.save();
                float f15 = 1.0f - f14;
                canvas2.translate((-an.M(24.0f)) * f15, an.M(24.0f) * f15);
                float V13 = an.V1(0.35f, 1.0f, f14);
                float f16 = z3;
                float f17 = measuredHeight;
                canvas2.scale(V13, V13, (drawable.getIntrinsicWidth() / 2.0f) + f16, (drawable.getIntrinsicHeight() / 2.0f) + f17);
                canvas2.rotate(60.0f * f15, (drawable.getIntrinsicWidth() / 2.0f) + f16, (drawable.getIntrinsicHeight() / 2.0f) + f17);
                if (z) {
                    float f18 = this.k0.f.c;
                    if (f18 <= 0.001f) {
                        f13 = 0.001f;
                        sin = 0.0f;
                    } else {
                        f13 = 0.001f;
                        double f19 = r5.f() * 6.283185307179586d;
                        sin = ((float) Math.sin((Math.sin(f19 / 3.0999999046325684d) * 0.6000000238418579d) + (f19 / 1.2999999523162842d))) * an.M(1.25f) * f18;
                    }
                    canvas2.translate(0.0f, sin);
                    float f20 = this.k0.f.c;
                    if (f20 <= f13) {
                        sin2 = 0.0f;
                    } else {
                        double f21 = r5.f() * 6.283185307179586d;
                        sin2 = ((float) Math.sin((Math.sin(f21 / 2.9000000953674316d) * 0.5d) + (f21 / 1.7000000476837158d) + 1.100000023841858d)) * f20 * 3.5f;
                    }
                    canvas2.rotate(sin2, (drawable.getIntrinsicWidth() / 2.0f) + f16, (drawable.getIntrinsicHeight() / 2.0f) + f17);
                }
                drawable.setBounds(z3, measuredHeight, drawable.getIntrinsicWidth() + z3, drawable.getIntrinsicHeight() + measuredHeight);
                drawable.setAlpha((int) (an.V1(1.0f, 0.6f, this.b.e(this.a)) * (1.0f - e3) * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            }
            if (z && e < 1.0f) {
                this.k0.b(canvas2, rectF, this.x0, paint.getColor());
            }
            if (this.w0) {
                f = 9.0f;
                V1 = an.V1(an.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - an.M(4.0f), e) - this.S, getMeasuredWidth() - an.M(9.0f), e3);
                V12 = an.V1(((getMeasuredHeight() - this.T) - an.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - an.M(24.0f), e3);
                Y1 = an.Y1(e3, getCircleHeight(), an.M(32.0f)) * e;
            } else {
                V1 = an.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - an.M(4.0f), e) - this.S;
                Y1 = getCircleHeight() * e;
                f = 9.0f;
                V12 = ((getMeasuredHeight() - this.T) - an.M(4.0f)) - (Y1 / 2.0f);
            }
            float f22 = V12;
            float f23 = V1;
            Drawable drawable2 = drawable;
            float V14 = an.V1(getCircleWidth(), hpVar.c() + an.M(!this.K ? 20.0f : 22.0f), e3);
            float V15 = an.V1(V14, Y1, this.s) * e;
            float f24 = V14 - V15;
            float f25 = f23 - (V15 / 2.0f);
            setPivotX(f25);
            setPivotY(f22);
            int i5 = z3;
            int i6 = measuredHeight;
            float V16 = an.V1(1.0f, 0.79f, this.r);
            if (e <= 0.0f) {
                canvas2.save();
                this.g0.rewind();
                float min = Math.min(V15, Y1) / 2.0f;
                RectF rectF2 = an.P;
                float f26 = f23 - V15;
                float f27 = Y1 / 2.0f;
                float f28 = f22 - f27;
                boolean z5 = z;
                float f29 = f22 + f27;
                rectF2.set(f26, f28, f23, f29);
                this.g0.addRoundRect(rectF2, min, min, Path.Direction.CW);
                float centerX = rectF2.centerX();
                float centerY = rectF2.centerY();
                if (this.r > 0.0f) {
                    Drawable drawable3 = this.u0;
                    if (drawable3 == null) {
                        i = save;
                        drawable3 = getContext().getResources().getDrawable(R.drawable.send_outline);
                        this.u0 = drawable3;
                    } else {
                        i = save;
                    }
                    f3 = e3;
                    drawable3.setColorFilter(paint.getColor(), PorterDuff.Mode.MULTIPLY);
                    sx3.d(this.u0, centerX, centerY, 17);
                    sx3.b(canvas2, this.u0, this.r);
                } else {
                    i = save;
                    f3 = e3;
                }
                canvas2.scale(V16, V16, centerX, centerY);
                if (this.v0 != null) {
                    Rect rect = an.Q;
                    rectF2.round(rect);
                    rect.inset(-an.M(7.0f), -an.M(7.0f));
                    this.v0.setBounds(rect);
                    this.v0.draw(canvas2);
                }
                if (!this.K) {
                    canvas2.drawPath(this.g0, paint);
                }
                canvas2.clipPath(this.g0);
                int i7 = (e2 > 0.0f ? 1 : (e2 == 0.0f ? 0 : -1));
                if (i7 > 0) {
                    Paint paint3 = this.h0;
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (e2 * 255.0f));
                    float M = an.M(8.66f);
                    rectF2.set(f25 - M, f22 - M, f25 + M, M + f22);
                    if (this.a0) {
                        long currentTimeMillis = System.currentTimeMillis() % 5400;
                        float f30 = (1520 * currentTimeMillis) / 5400.0f;
                        float max = Math.max(0.0f, f30 - 20.0f);
                        int i8 = 0;
                        while (i8 < 4) {
                            int i9 = i8 * 1350;
                            fg4 fg4Var = this.b0;
                            f30 += fg4Var.getInterpolation((r38 - i9) / 667.0f) * 250.0f;
                            max += fg4Var.getInterpolation((r38 - (i9 + 667)) / 667.0f) * 250.0f;
                            i8++;
                            currentTimeMillis = currentTimeMillis;
                        }
                        f6 = f23;
                        f7 = f25;
                        canvas2 = canvas;
                        paint2 = paint;
                        f8 = e2;
                        i3 = i5;
                        f9 = f26;
                        f10 = f27;
                        f4 = 0.0f;
                        i4 = i7;
                        f12 = 0.6f;
                        canvas2.drawArc(an.P, max, f30 - max, false, paint3);
                    } else {
                        f6 = f23;
                        f7 = f25;
                        paint2 = paint;
                        f8 = e2;
                        i3 = i5;
                        f9 = f26;
                        f10 = f27;
                        f4 = 0.0f;
                        i4 = i7;
                        f12 = 0.6f;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF2, (-90.0f) + ((((System.currentTimeMillis() % 3000) / 1000.0f) * 120.0f) % 360.0f), this.f0.f(false, this.d0) * 360.0f, false, paint3);
                    }
                    canvas2.save();
                    float V17 = an.V1(1.0f, f12, f8);
                    canvas2.scale(V17, V17, f7, f22);
                    invalidate();
                } else {
                    f6 = f23;
                    f7 = f25;
                    paint2 = paint;
                    f8 = e2;
                    i3 = i5;
                    f9 = f26;
                    f10 = f27;
                    f4 = 0.0f;
                    i4 = i7;
                }
                if (f3 > f4) {
                    if (this.w0) {
                        hpVar.o((f6 - hpVar.d) - an.M(11.0f), f28, f6 - an.M(11.0f), f29);
                    } else if (this.K) {
                        hpVar.o(rectF.left + an.M(10.0f), rectF.top, rectF.right, rectF.bottom);
                    } else {
                        hpVar.o((getMeasuredWidth() - hpVar.d) - an.M(20.0f), getMeasuredHeight() - an.M(48.0f), getMeasuredWidth() - an.M(20.0f), getMeasuredHeight());
                    }
                    f11 = 1.0f;
                    hpVar.C = (int) ((1.0f - f8) * f3 * 255.0f);
                    hpVar.draw(canvas2);
                } else {
                    f11 = 1.0f;
                }
                this.h.setAlpha((int) ((f11 - f3) * (f11 - f8) * 255.0f));
                int i10 = this.O;
                Drawable drawable4 = this.h;
                if (i10 > 0) {
                    drawable4.setBounds((int) (f7 - (drawable4.getIntrinsicWidth() / 2.0f)), (int) (f22 - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + f7), (int) ((this.h.getIntrinsicHeight() / 2.0f) + f22));
                } else {
                    drawable4.setBounds(i3, i6, drawable2.getIntrinsicWidth() + i3, drawable2.getIntrinsicHeight() + i6);
                }
                if (e >= 1.0f && f3 <= f4 && f8 <= f4 && V15 > f4) {
                    this.n0 = f7;
                    this.o0 = f22;
                    this.p0 = f10;
                    this.q0 = this.h.getBounds().left;
                    this.r0 = this.h.getBounds().top;
                    this.s0 = true;
                }
                this.h.draw(canvas2);
                if (!z5 || f8 > f4 || f3 > f4 || V15 <= f4) {
                    f2 = f6;
                } else {
                    RectF rectF3 = this.l0;
                    f2 = f6;
                    rectF3.set(f9, f28, f2, f29);
                    this.k0.b(canvas2, rectF3, this.x0, paint2.getColor());
                }
                if (i4 > 0) {
                    canvas2.restore();
                }
                canvas2.restore();
            } else {
                i = save;
                f2 = f23;
                f3 = e3;
                paint2 = paint;
                f4 = 0.0f;
            }
            hp hpVar2 = this.i0;
            i2 = (1.0f - f3) * hpVar2.i();
            if (!this.L) {
                float max2 = Math.max(hpVar2.c() + an.M(f), an.M(18.0f));
                if (this.w0) {
                    measuredWidth = (f2 - an.M(50.0f)) + f24;
                    measuredHeight2 = (max2 / 2.0f) + (f22 - (getCircleHeight() / 2.0f));
                    f5 = an.M(0.66f);
                } else {
                    float f31 = max2 / 2.0f;
                    measuredWidth = (getMeasuredWidth() - this.S) - f31;
                    measuredHeight2 = (getMeasuredHeight() - this.T) - f31;
                    f5 = f4;
                }
                float f32 = max2 / 2.0f;
                hpVar2.setBounds((int) (measuredWidth - f32), (int) ((measuredHeight2 - f32) - f5), (int) (measuredWidth + f32), (int) ((measuredHeight2 + f32) - f5));
                if (i2 > f4) {
                    float V18 = an.V1(1.0f, 0.85f, this.r);
                    canvas2.save();
                    canvas2.scale(V18, V18, measuredWidth, measuredHeight2);
                    if (!this.K) {
                        canvas2.drawCircle(measuredWidth, measuredHeight2, (an.M(2.0f) + f32) * i2 * this.j0, ord.ym);
                        canvas2.drawCircle(measuredWidth, measuredHeight2, f32 * i2 * this.j0, paint2);
                    }
                    hpVar2.C = (int) (i2 * 255.0f);
                    hpVar2.draw(canvas2);
                    canvas2.restore();
                }
            }
            if (i2 < 1.0f) {
                int M2 = an.M(8.0f);
                float f33 = f3;
                int V19 = (int) an.V1(((getMeasuredWidth() - (getCircleWidth() / 2.0f)) - this.S) + an.M(12.0f), f2 - an.M(2.0f), f33);
                int V110 = (int) an.V1(((getMeasuredHeight() - (getCircleHeight() / 2.0f)) - this.T) + an.M(10.0f), getMeasuredHeight() - an.M(12.0f), f33);
                int i11 = V19 - M2;
                int i12 = V110 - M2;
                int i13 = V19 + M2;
                int i14 = V110 + M2;
                nn nnVar = this.n;
                nnVar.setBounds(i11, i12, i13, i14);
                nnVar.w = (int) ((1.0f - i2) * 255.0f);
                nnVar.draw(canvas2);
            }
            if (!this.K) {
                canvas2.restore();
            }
            canvas2.restoreToCount(i);
            super.onDraw(canvas);
        }
        j = 1200;
        z = false;
        if (z) {
        }
        j2 = 0;
        z2 = this.K;
        paint = this.J;
        if (z2) {
        }
        if (z) {
        }
        if (!c()) {
        }
        if (this.K) {
        }
        float e22 = this.e0.e(this.c0);
        e = this.V.e(f());
        float e32 = (1.0f - this.r) * this.I.e(this.w <= j2 && !this.y);
        float f142 = this.t0.f(false, 1.0f);
        if (e < 1.0f) {
        }
        if (z) {
            this.k0.b(canvas2, rectF, this.x0, paint.getColor());
        }
        if (this.w0) {
        }
        float f222 = V12;
        float f232 = V1;
        Drawable drawable22 = drawable;
        float V142 = an.V1(getCircleWidth(), hpVar.c() + an.M(!this.K ? 20.0f : 22.0f), e32);
        float V152 = an.V1(V142, Y1, this.s) * e;
        float f242 = V142 - V152;
        float f252 = f232 - (V152 / 2.0f);
        setPivotX(f252);
        setPivotY(f222);
        int i52 = z3;
        int i62 = measuredHeight;
        float V162 = an.V1(1.0f, 0.79f, this.r);
        if (e <= 0.0f) {
        }
        hp hpVar22 = this.i0;
        i2 = (1.0f - f3) * hpVar22.i();
        if (!this.L) {
        }
        if (i2 < 1.0f) {
        }
        if (!this.K) {
        }
        canvas2.restoreToCount(i);
        super.onDraw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r0 < (r3 - ((int) an.V1((r8.T + getCircleHeight()) + r8.T, an.M(32.0f), r8.w > 0 ? 1.0f : 0.0f)))) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (motionEvent.getX() >= getWidth() - l()) {
                float y = motionEvent.getY();
                int height = getHeight();
                getMeasuredHeight();
            }
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlurredBackgroundDrawable(eo0 eo0Var) {
        this.v0 = eo0Var;
        eo0Var.s(an.M(22.0f));
        this.v0.r(an.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.O = i;
        this.P = i;
    }

    public void setEffect(long j) {
        TLRPC.TL_availableEffect b1 = kq7.w1(mfe.w0).b1(j);
        setEmoji(b1 != null ? p24.g(b1.emoticon) : null);
    }

    public void setEmoji(Drawable drawable) {
        this.n.g(drawable, true);
    }

    public void setEphemeralFactor(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setIconDimmed(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    public void setLocked(boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        invalidate();
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.W.c(z);
    }

    public void setResourceId(int i) {
        if (this.d != i) {
            this.d = i;
            this.e = getContext().getResources().getDrawable(i).mutate();
            this.f = getContext().getResources().getDrawable(i).mutate();
            this.h = getContext().getResources().getDrawable(i).mutate();
            invalidate();
        }
    }

    public void setSameWidthFactor(float f) {
        if (this.s != f) {
            this.s = f;
            invalidate();
        }
    }

    @Override // x66
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        kl4.b(this, z);
    }

    public void setScrimViewBackgroundColor(int i) {
        this.Q = i;
        this.R.setColor(i);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0 || drawable == this.n || drawable == this.H || super.verifyDrawable(drawable);
    }
}
