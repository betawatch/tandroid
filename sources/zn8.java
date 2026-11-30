// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class zn8 extends FrameLayout implements sc6 {
    public final he1 E;
    public boolean F;
    public final s59 G;
    public boolean H;
    public boolean I;
    public py2 J;
    public boolean K;
    public boolean L;
    public final mm M;
    public final mm N;
    public mi2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final trb c;
    public float d;
    public boolean e;
    public final xn8 f;
    public final xn8 h;
    public final int n;
    public boolean r;
    public float s;
    public final yn8 w;
    public ValueAnimator x;
    Path y;

    public zn8(int i, trb trbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new mm(this);
        this.N = new mm(this);
        this.P = 0.0f;
        this.n = i;
        he1 he1Var = new he1();
        this.E = he1Var;
        he1Var.n = 1.2f;
        he1Var.k = false;
        he1Var.m = 4.0f;
        LinearLayout i2 = jl9.i(context, 0);
        xn8 xn8Var = new xn8(this, context, (byte) 0);
        this.f = xn8Var;
        xn8Var.b(0.35f, 350L, v43.h);
        xn8Var.setGravity(17);
        xn8Var.setTextColor(-1);
        xn8Var.setTextSize(hl.M(14.0f));
        xn8Var.setTypeface(hl.o());
        s59 s59Var = new s59(context);
        this.G = s59Var;
        s59Var.setColorFilter(-1);
        s59Var.setVisibility(8);
        yn8 yn8Var = new yn8(this, context);
        this.w = yn8Var;
        yn8Var.addView(i2, rwe.e(-2, -2, 17));
        int o = fn2.o(-1, lq7.E1);
        yn8Var.setBackground(xrb.i0(i, i, i, i, 0, o, o));
        i2.addView(xn8Var, rwe.r(-2, -2, 16));
        i2.addView(s59Var, rwe.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(yn8Var);
        setOutlineProvider(xlc.b);
        byte b = 1;
        setClipToOutline(true);
        c3f.b(this, 0.02f, 1.2f);
        if (z) {
            xn8 xn8Var2 = new xn8(this, context, b);
            this.h = xn8Var2;
            xn8Var2.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
            xn8Var2.setGravity(17);
            vsb.U(xn8Var2, xrb.Ji, trbVar);
            xn8Var2.setTextSize(hl.M(14.0f));
            xn8Var2.setTypeface(hl.o());
            xn8Var2.getDrawable().K = true;
            int M = hl.M(8.0f);
            int o2 = fn2.o(-1, lq7.E1);
            xn8Var2.setBackground(xrb.i0(M, M, M, M, 0, o2, o2));
            addView(xn8Var2);
            paint.setColor(xrb.v0(xrb.Fi, trbVar));
            this.b = true;
            this.c = trbVar;
            e();
        }
    }

    @Override // sc6
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        xn8 xn8Var = this.f;
        if (z && xn8Var.c.h()) {
            xn8Var.a();
        }
        xn8Var.c(str, z, true);
        yn8 yn8Var = this.w;
        yn8Var.setContentDescription(str);
        if (this.L) {
            return;
        }
        yn8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        xn8 xn8Var = this.h;
        xn8Var.c(charSequence, z2, true);
        xn8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.x.cancel();
        }
        if (!z) {
            this.s = this.r ? 1.0f : 0.0f;
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.r ? 1.0f : 0.0f);
        this.x = ofFloat;
        ofFloat.addUpdateListener(new ce0(this, (byte) 10));
        this.x.addListener(new sb8(this, (byte) 16));
        this.x.setDuration(250L);
        this.x.setInterpolator(v43.f);
        this.x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M;
        py2 py2Var = this.J;
        xn8 xn8Var = this.h;
        if (py2Var != null) {
            oy2 oy2Var = py2Var.a;
            if (oy2Var.h == 0) {
                M = 0;
            } else {
                M = hl.M(11.0f) + oy2Var.s;
            }
            float M2 = ((M * 0.85f) + hl.M(3.0f)) / 2.0f;
            mm mmVar = this.M;
            mmVar.e(false, M2);
            float e = (xn8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + hl.M(3.0f);
            mm mmVar2 = this.N;
            mmVar2.e(false, e);
            xn8Var.setTranslationX(-mmVar.c);
            this.J.setTranslationX(mmVar2.c - mmVar.c);
        } else if (xn8Var != null) {
            xn8Var.setTranslationX(0.0f);
        }
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.s;
        trb trbVar = this.c;
        boolean z = this.b;
        int i = this.n;
        Paint paint = this.a;
        if (f != 1.0f || !this.F) {
            boolean z2 = this.e;
            float f2 = this.d;
            if (z2) {
                float f3 = f2 + 0.016f;
                this.d = f3;
                if (f3 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f4 = f2 - 0.016f;
                this.d = f4;
                if (f4 < 1.0f) {
                    this.e = true;
                }
            }
            if (this.K) {
                mo8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f5 = i;
                canvas.drawRoundRect(rectF, f5, f5, mo8.d().e());
            } else {
                if (z) {
                    paint.setColor(xrb.v0(xrb.Fi, trbVar));
                }
                paint.setAlpha(lq7.d4);
                float f6 = i;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            invalidate();
        }
        boolean z3 = g11.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            he1 he1Var = this.E;
            he1Var.f = measuredWidth;
            he1Var.a(i, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(xrb.v0(xrb.Fi, trbVar));
            }
            paint.setAlpha((int) (this.s * 255.0f));
            if (this.s != 1.0f) {
                this.y.rewind();
                this.y.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.s, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.y);
                float f7 = i;
                canvas.drawRoundRect(rectF, f7, f7, paint);
                canvas.restore();
            } else {
                float f8 = i;
                canvas.drawRoundRect(rectF, f8, f8, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f = this.s;
        xn8 xn8Var = this.h;
        xn8Var.setAlpha(f);
        xn8Var.setTranslationY((1.0f - this.s) * hl.M(12.0f));
        float f2 = 1.0f - this.s;
        yn8 yn8Var = this.w;
        yn8Var.setAlpha(f2);
        yn8Var.setTranslationY((-hl.M(12.0f)) * this.s);
        yn8Var.setVisibility(this.s == 1.0f ? 4 : 0);
        xn8Var.setVisibility(this.s == 0.0f ? 4 : 0);
        invalidate();
    }

    public s59 getIconView() {
        return this.G;
    }

    public in getTextView() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.w.isEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.w.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setIcon(int i) {
        s59 s59Var = this.G;
        s59Var.f(i, 24, 24, null);
        he1 he1Var = this.E;
        he1Var.g = 2.0f;
        he1Var.p = new hk8(this, (byte) 1);
        invalidate();
        s59Var.setVisibility(0);
    }

    @Override // sc6
    public void setLoading(boolean z) {
        if (this.Q != z) {
            ValueAnimator valueAnimator = this.R;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.R = null;
            }
            float f = this.P;
            this.Q = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.R = ofFloat;
            ofFloat.addUpdateListener(new p18(this, (byte) 11));
            this.R.addListener(new jg4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(v43.h);
            this.R.start();
        }
    }

    public zn8(trb trbVar, Context context, boolean z) {
        this(hl.M(8.0f), trbVar, context, z);
    }
}
