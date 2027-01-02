// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xm8 extends FrameLayout implements tb6 {
    public ValueAnimator H;
    Path I;
    public final af1 J;
    public boolean K;
    public final p39 L;
    public boolean M;
    public boolean N;
    public mx2 O;
    public boolean P;
    public boolean Q;
    public final un R;
    public final un S;
    public qh2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final ave c;
    public float d;
    public boolean e;
    public long f;
    public final um8 h;
    public final vm8 n;
    public final vm8 r;
    public final int s;
    public boolean w;
    public float x;
    public final wm8 y;

    public xm8(int i, ave aveVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new um8(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new un(this);
        this.S = new un(this);
        this.U = 0.0f;
        this.s = i;
        af1 af1Var = new af1();
        this.J = af1Var;
        af1Var.n = 1.2f;
        af1Var.k = false;
        af1Var.m = 4.0f;
        LinearLayout j = s98.j(context, 0);
        vm8 vm8Var = new vm8(this, context, (byte) 0);
        this.n = vm8Var;
        vm8Var.b(0.35f, 350L, q33.h);
        vm8Var.setGravity(17);
        vm8Var.setTextColor(-1);
        vm8Var.setTextSize(pm.M(14.0f));
        vm8Var.setTypeface(pm.o());
        p39 p39Var = new p39(context);
        this.L = p39Var;
        p39Var.setColorFilter(-1);
        p39Var.setVisibility(8);
        wm8 wm8Var = new wm8(this, context);
        this.y = wm8Var;
        wm8Var.addView(j, f2i.e(-2, -2, 17));
        int p = im2.p(-1, jq7.E1);
        wm8Var.setBackground(eve.h0(i, i, i, i, 0, p, p));
        j.addView(vm8Var, f2i.r(-2, -2, 16));
        j.addView(p39Var, f2i.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(wm8Var);
        setOutlineProvider(xqf.b);
        byte b = 1;
        setClipToOutline(true);
        bai.b(this, 0.02f, 1.2f);
        if (z) {
            vm8 vm8Var2 = new vm8(this, context, b);
            this.r = vm8Var2;
            vm8Var2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
            vm8Var2.setGravity(17);
            fwe.U(vm8Var2, eve.Bi, aveVar);
            vm8Var2.setTextSize(pm.M(14.0f));
            vm8Var2.setTypeface(pm.o());
            vm8Var2.getDrawable().K = true;
            int M = pm.M(8.0f);
            int p2 = im2.p(-1, jq7.E1);
            vm8Var2.setBackground(eve.h0(M, M, M, M, 0, p2, p2));
            addView(vm8Var2);
            paint.setColor(eve.u0(eve.xi, aveVar));
            this.b = true;
            this.c = aveVar;
            e();
        }
    }

    @Override // tb6
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        vm8 vm8Var = this.n;
        if (z && vm8Var.c.h()) {
            vm8Var.a();
        }
        vm8Var.c(str, z, true);
        wm8 wm8Var = this.y;
        wm8Var.setContentDescription(str);
        if (this.Q) {
            return;
        }
        wm8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        vm8 vm8Var = this.r;
        vm8Var.c(charSequence, z2, true);
        vm8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
        }
        if (!z) {
            this.x = this.w ? 1.0f : 0.0f;
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, this.w ? 1.0f : 0.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new uf0(this, (byte) 9));
        this.H.addListener(new rr7(this, (byte) 28));
        this.H.setDuration(250L);
        this.H.setInterpolator(q33.f);
        this.H.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        long j;
        long min;
        mx2 mx2Var = this.O;
        vm8 vm8Var = this.r;
        if (mx2Var != null) {
            un unVar = this.R;
            unVar.f(false, (((mx2Var.a.g == 0 ? 0 : pm.M(11.0f) + r2.r) * 0.85f) + pm.M(3.0f)) / 2.0f);
            float e = (vm8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + pm.M(3.0f);
            un unVar2 = this.S;
            unVar2.f(false, e);
            vm8Var.setTranslationX(-unVar.c);
            this.O.setTranslationX(unVar2.c - unVar.c);
        } else if (vm8Var != null) {
            vm8Var.setTranslationX(0.0f);
        }
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z = i21.a;
        boolean z2 = this.N;
        float f2 = this.x;
        boolean z3 = !(f2 == 1.0f && this.K) && (this.P || !z2);
        ave aveVar = this.c;
        boolean z4 = this.b;
        int i = this.s;
        Paint paint = this.a;
        if (f2 == 1.0f && this.K) {
            f = 1.0f;
            j = 0;
        } else if (this.P) {
            j = 0;
            long uptimeMillis = SystemClock.uptimeMillis();
            long j2 = this.f;
            if (j2 == 0) {
                f = 1.0f;
                min = 0;
            } else {
                f = 1.0f;
                min = Math.min(uptimeMillis - j2, 100L);
            }
            this.f = uptimeMillis;
            float f3 = (min * 0.96f) / 1000.0f;
            boolean z5 = this.e;
            float f4 = this.d;
            if (z5) {
                float f5 = f4 + f3;
                this.d = f5;
                if (f5 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f6 = f4 - f3;
                this.d = f6;
                if (f6 < f) {
                    this.e = true;
                }
            }
            kn8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f7 = i;
            canvas.drawRoundRect(rectF, f7, f7, kn8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(eve.u0(eve.xi, aveVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(jq7.d4);
            float f8 = i;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        af1 af1Var = this.J;
        if (!z2) {
            af1Var.f = getMeasuredWidth();
            af1Var.a(i, canvas, rectF, null);
        }
        if (z3) {
            wg2.e().c((z2 || af1Var.g >= f) ? 15 : 30, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(eve.u0(eve.xi, aveVar));
            }
            paint.setAlpha((int) (this.x * 255.0f));
            if (this.x != f) {
                this.I.rewind();
                this.I.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.x, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.I);
                float f9 = i;
                canvas.drawRoundRect(rectF, f9, f9, paint);
                canvas.restore();
            } else {
                float f10 = i;
                canvas.drawRoundRect(rectF, f10, f10, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f = this.x;
        vm8 vm8Var = this.r;
        vm8Var.setAlpha(f);
        vm8Var.setTranslationY((1.0f - this.x) * pm.M(12.0f));
        float f2 = 1.0f - this.x;
        wm8 wm8Var = this.y;
        wm8Var.setAlpha(f2);
        wm8Var.setTranslationY((-pm.M(12.0f)) * this.x);
        wm8Var.setVisibility(this.x == 1.0f ? 4 : 0);
        vm8Var.setVisibility(this.x == 0.0f ? 4 : 0);
        invalidate();
    }

    public p39 getIconView() {
        return this.L;
    }

    public xo getTextView() {
        return this.n;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.y.isEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.y.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setIcon(int i) {
        p39 p39Var = this.L;
        p39Var.f(i, 24, 24, null);
        n39 animatedDrawable = p39Var.getAnimatedDrawable();
        animatedDrawable.f0 = animatedDrawable.e[1] >= 60;
        af1 af1Var = this.J;
        af1Var.g = 2.0f;
        af1Var.p = new um8(this, (byte) 1);
        invalidate();
        p39Var.setVisibility(0);
    }

    @Override // tb6
    public void setLoading(boolean z) {
        if (this.V != z) {
            ValueAnimator valueAnimator = this.W;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.W = null;
            }
            float f = this.U;
            this.V = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.W = ofFloat;
            ofFloat.addUpdateListener(new x46(this, (byte) 25));
            this.W.addListener(new ph4(this, z, (byte) 23));
            this.W.setDuration(320L);
            this.W.setInterpolator(q33.h);
            this.W.start();
        }
    }

    public xm8(ave aveVar, Context context, boolean z) {
        this(pm.M(8.0f), aveVar, context, z);
    }
}
