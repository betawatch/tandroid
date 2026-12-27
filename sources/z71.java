// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class z71 extends FrameLayout implements ln6, hrd {
    public int H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public b31 N;
    public float O;
    public ValueAnimator P;
    public boolean Q;
    public wn6 R;
    public boolean S;
    public float T;
    public boolean U;
    public ValueAnimator V;
    public boolean W;
    public krd a;
    public float a0;
    public int b;
    public ValueAnimator b0;
    public final Paint c;
    public int c0;
    public final hp d;
    public boolean d0;
    public final hp e;
    public boolean e0;
    public final hp f;
    public Drawable f0;
    public float g0;
    public float h;
    public boolean h0;
    public ValueAnimator i0;
    public lm2 j0;
    public int k0;
    public boolean l0;
    public int m0;
    public final go n;
    public boolean n0;
    public int o0;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public z71(krd krdVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        d93 d93Var = d93.h;
        this.n = new go(350L, d93Var);
        this.J = -1;
        this.L = true;
        this.M = 0;
        this.O = 0.0f;
        this.T = 0.0f;
        this.a0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = true;
        this.k0 = e38.d4;
        this.s = z;
        this.a = krdVar;
        m6h.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, tzg.c(-1.0f, -1));
        if (z) {
            int M = an.M(8.0f);
            int i = ord.xi;
            int u0 = ord.u0(i, krdVar);
            this.H = u0;
            ShapeDrawable Z = ord.Z(M, u0);
            msd M2 = qsd.M(i);
            setBackground(Z);
            qsd.j(this, Z, M2, null, krdVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(ord.u0(ord.Bi, krdVar));
        hp hpVar = new hp(true, true, false, false, true);
        this.d = hpVar;
        hpVar.n(0.3f, 250L, d93Var);
        hpVar.setCallback(this);
        hpVar.w(an.M(14.0f));
        if (z) {
            hpVar.x(an.o());
        }
        hpVar.b = 1;
        hp hpVar2 = new hp(j(), true, false);
        this.e = hpVar2;
        hpVar2.n(0.3f, 250L, d93Var);
        hpVar2.setCallback(this);
        hpVar2.w(an.M(12.0f));
        hpVar2.b = 1;
        hp hpVar3 = new hp(false, false, true);
        this.f = hpVar3;
        hpVar3.n(0.3f, 250L, d93Var);
        hpVar3.setCallback(this);
        hpVar3.w(an.M(12.0f));
        hpVar3.x(an.o());
        hpVar3.t("", true, true);
        hpVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + an.M(15.66f), this.n.f(false, this.h)) + this.d.c() + (this.e0 ? an.M(12.0f) : 0.0f)));
    }

    private void setRippleColor(int i) {
        View view = this.r;
        Drawable background = view.getBackground();
        if (background == null || this.K != i) {
            this.K = i;
            if (background instanceof RippleDrawable) {
                ((RippleDrawable) background).setColor(ColorStateList.valueOf(i));
            } else {
                int i2 = this.b;
                view.setBackground(ord.W(i, i2, i2));
            }
        }
    }

    @Override // ln6
    public final boolean a() {
        return this.U;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        byte b = 1;
        hp hpVar = this.f;
        if (z) {
            hpVar.a();
            int i2 = this.c0;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.b0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.b0 = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new x71(this, (byte) 0));
                this.b0.addListener(new y71(this, b));
                w50.p(2.0f, this.b0);
                this.b0.setDuration(200L);
                this.b0.start();
            }
        }
        this.c0 = i;
        this.h = (i != 0 || this.d0) ? 1.0f : 0.0f;
        hpVar.t(qo6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable Z = ord.Z(an.M(this.b), this.H);
        if (this.y) {
            setBackground(Z);
            return;
        }
        msd M = qsd.M(this.x ? ord.ib : ord.xi);
        krd krdVar = this.a;
        setBackground(Z);
        qsd.j(this, Z, M, null, krdVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.H = ord.u0(ord.ib, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        byte b = 0;
        boolean z2 = charSequence != null;
        hp hpVar = this.e;
        if (z) {
            hpVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.Q || z2) {
            hpVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.P = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O, 0.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new x71(this, (byte) 3));
            this.P.addListener(new y71(this, b));
            this.P.setDuration(200L);
            this.P.setInterpolator(d93.f);
            this.P.start();
        }
        if (this.Q || !z2) {
            return;
        }
        this.Q = true;
        ValueAnimator valueAnimator2 = this.P;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.P = null;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.O, 1.0f);
        this.P = ofFloat2;
        ofFloat2.addUpdateListener(new x71(this, (byte) 4));
        this.P.setDuration(200L);
        this.P.setInterpolator(d93.f);
        this.P.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        hp hpVar = this.d;
        if (z) {
            hpVar.a();
        }
        hpVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.h0;
    }

    public boolean j() {
        return !(this instanceof yl1);
    }

    public final void k() {
        this.e0 = true;
        Drawable mutate = getContext().getDrawable(R.drawable.mini_boost_button).mutate();
        this.f0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(this.H, PorterDuff.Mode.SRC_IN));
    }

    public final void l() {
        this.l0 = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int wrapWidth;
        boolean z;
        float f;
        this.r.draw(canvas);
        if (this.S) {
            boolean z2 = this.U;
            wn6 wn6Var = this.R;
            if (z2) {
                if (wn6Var == null) {
                    wn6 wn6Var2 = new wn6(this.a);
                    this.R = wn6Var2;
                    wn6Var2.setCallback(this);
                    wn6 wn6Var3 = this.R;
                    wn6Var3.t = 2.0f;
                    wn6Var3.D = true;
                    wn6Var3.x.setStrokeWidth(0.0f);
                    this.R.g(ord.q1(0.02f, -1), ord.q1(0.375f, -1));
                }
                wn6 wn6Var4 = this.R;
                wn6Var4.c = -1L;
                wn6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.R.k(this.b);
                this.R.draw(canvas);
            } else if (wn6Var != null) {
                wn6Var.a();
                this.R.draw(canvas);
                if (this.R.c()) {
                    this.R.b = -1L;
                }
            }
        }
        float f2 = this.T;
        hp hpVar = this.d;
        if (f2 > 0.0f) {
            lm2 lm2Var = this.j0;
            if (lm2Var == null) {
                lm2Var = new lm2(hpVar.a.getColor());
                this.j0 = lm2Var;
            }
            if (this.W) {
                lm2Var.setBounds(0, 0, getWidth(), getHeight());
                this.j0.setAlpha((int) (this.T * 255.0f));
                float V1 = an.V1(0.6f, 1.0f, this.T);
                canvas.save();
                canvas.scale(V1, V1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.j0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.T) * an.M(24.0f));
                this.j0.setBounds(0, M, getWidth(), getHeight() + M);
                this.j0.setAlpha((int) (this.T * 255.0f));
                this.j0.draw(canvas);
            }
            invalidate();
        }
        float f3 = this.T;
        if (f3 < 1.0f) {
            if (f3 != 0.0f) {
                canvas.save();
                boolean z3 = this.W;
                float f4 = this.T;
                if (z3) {
                    float f5 = 1.0f - (f4 * 0.2f);
                    canvas.scale(f5, f5, getWidth() / 2.0f, getHeight() / 2.0f);
                } else {
                    canvas.translate(0.0f, (int) (f4 * an.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.T * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = hpVar.c();
            float f6 = this.n.f(false, this.h);
            float M2 = this.e0 ? an.M(12.0f) : 0.0f;
            float M3 = an.M(15.66f);
            hp hpVar2 = this.f;
            float b = b(hpVar2.c() + M3, f6) + c + M2;
            Rect rect = an.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - hpVar.e) / 2.0f) - an.M(1.0f)), (int) kl4.x(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + hpVar.e) / 2.0f) - an.M(1.0f)));
            rect.offset(0, (int) ((-an.M(7.0f)) * this.O));
            hpVar.C = (int) (an.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * this.k0);
            hpVar.setBounds(rect);
            hpVar.draw(canvas);
            if (this.Q) {
                hp hpVar3 = this.e;
                b = hpVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - hpVar3.e) / 2.0f) - an.M(1.0f)), (int) kl4.x(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + hpVar3.e) / 2.0f) - an.M(1.0f)));
                rect.offset(0, an.M(11.0f));
                canvas.save();
                float V12 = an.V1(0.1f, 1.0f, this.O);
                canvas.scale(V12, V12, rect.centerX(), rect.bottom);
                hpVar3.C = (int) (an.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * 200.0f * this.O);
                hpVar3.setBounds(rect);
                hpVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (xr1.x(getMeasuredWidth(), b, 2.0f, c) + an.M(this.L ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - an.M(18.0f)) / 2.0f), (int) (Math.max(an.M(9.0f), hpVar2.c() + M2) + xr1.x(getMeasuredWidth(), b, 2.0f, c) + an.M((this.L ? 5 : 2) + 8)), (int) ((an.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = an.P;
            rectF.set(rect);
            if (this.a0 != 1.0f) {
                canvas.save();
                float f7 = this.a0;
                canvas.scale(f7, f7, rect.centerX(), rect.centerY());
            }
            if (this.L) {
                f = 0.5f;
                int V13 = (int) (an.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * this.k0 * f6 * f6);
                Paint paint = this.c;
                paint.setAlpha(V13);
                float M4 = an.M(this.e0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = hpVar2.i;
            rect.offset(-an.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -an.M(0.4f));
            float h = kl4.h(1.0f, this.T, this.k0, f6);
            if (this.L) {
                f = 1.0f;
            }
            hpVar2.C = (int) (h * f);
            hpVar2.setBounds(rect);
            canvas.save();
            if (this.L && this.e0) {
                this.f0.setAlpha((int) ((1.0f - this.T) * this.k0 * f6 * 1.0f));
                this.f0.setBounds(an.M(1.0f) + rect.left, an.M(2.0f) + rect.top, this.f0.getIntrinsicWidth() + an.M(1.0f) + rect.left, this.f0.getIntrinsicHeight() + an.M(2.0f) + rect.top);
                this.f0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            hpVar2.draw(canvas);
            canvas.restore();
            if (this.a0 != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
        if (!this.w || this.o0 == (wrapWidth = getWrapWidth())) {
            return;
        }
        this.o0 = wrapWidth;
        requestLayout();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s && isClickable() && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.w) {
            if (!this.n0) {
                super.onMeasure(i, i2);
                return;
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(Math.max(this.d.c() + getPaddingLeft() + getPaddingRight(), this.m0), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
                return;
            }
        }
        int wrapWidth = getWrapWidth();
        this.o0 = wrapWidth;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(wrapWidth, View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        View view = this.r;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
    }

    public void setColor(int i) {
        if (this.s) {
            this.y = true;
            int M = an.M(this.b);
            this.H = i;
            setBackground(ord.Z(M, i));
            return;
        }
        this.I = true;
        this.d.u(i);
        int q1 = ord.q1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(ord.W(q1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.L = z;
        float M = an.M(z ? 12.0f : 14.0f);
        hp hpVar = this.f;
        hpVar.w(M);
        hpVar.u(this.L ? this.H : this.d.a.getColor());
    }

    public void setCounterColor(int i) {
        this.f.u(i);
        this.f0.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.h0 != z) {
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            float f = this.g0;
            this.h0 = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.i0 = ofFloat;
            ofFloat.addUpdateListener(new x71(this, (byte) 1));
            this.i0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        hp hpVar = this.d;
        if (z) {
            d();
            hpVar.x(an.o());
        } else {
            setBackground(null);
            hpVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.S = z;
    }

    public void setGlobalAlpha(float f) {
        this.k0 = (int) (f * 255.0f);
    }

    @Override // ln6
    public void setLoading(boolean z) {
        if (this.U != z) {
            if (this.S) {
                this.U = z;
                invalidate();
                return;
            }
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V = null;
            }
            float f = this.T;
            this.U = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.V = ofFloat;
            ofFloat.addUpdateListener(new x71(this, (byte) 2));
            this.V.addListener(new a8((byte) 9, (Object) this, z));
            this.V.setDuration(this.W ? 240L : 320L);
            this.V.setInterpolator(d93.h);
            this.V.start();
        }
    }

    public void setMinWidth(int i) {
        this.n0 = true;
        this.m0 = i;
    }

    public void setRoundRadius(int i) {
        this.b = i;
        if (this.s) {
            d();
        } else {
            setBackground(null);
        }
        this.r.setBackground(null);
        updateColors();
    }

    public void setScaleLoading(boolean z) {
        this.W = z;
    }

    public void setShowZero(boolean z) {
        this.d0 = z;
    }

    public void setText(CharSequence charSequence) {
        i(charSequence, false, true);
    }

    public void setTextAlpha(float f) {
        this.d.C = (int) (f * 255.0f);
    }

    public void setTextColor(int i) {
        this.J = -1;
        this.I = true;
        hp hpVar = this.d;
        hpVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(ord.q1(0.1f, hpVar.a.getColor()));
    }

    public void setTextColorKey(int i) {
        this.J = i;
        this.I = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    public void updateColors() {
        if (!this.y) {
            this.H = ord.u0(this.x ? ord.ib : ord.xi, this.a);
        }
        boolean z = this.I;
        hp hpVar = this.d;
        if (!z) {
            int i = this.J;
            if (i < 0) {
                i = this.s ? this.x ? ord.jb : ord.Bi : ord.xi;
            }
            hpVar.u(ord.u0(i, this.a));
        }
        if (this.s) {
            setRippleColor(ord.u0(ord.c6, this.a));
        } else if (!this.I) {
            setRippleColor(ord.q1(0.1f, hpVar.a.getColor()));
        }
        if (!this.I) {
            this.e.u(ord.u0(this.s ? this.x ? ord.jb : ord.Bi : ord.xi, this.a));
        }
        this.f.u(this.H);
        this.c.setColor(ord.u0(ord.Bi, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.R == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public z71(Context context, krd krdVar) {
        this(krdVar, context, true);
    }
}
