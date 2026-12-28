// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class y92 extends z92 {
    public final View H0;
    public o61 I0;
    public final ImageReceiver J0;
    public final sd0 K0;
    public final qeb L0;

    public y92(wie wieVar, Context context, boolean z) {
        super(wieVar, context, z);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.J0 = imageReceiver;
        this.K0 = new sd0((wie) null);
        qeb qebVar = new qeb(null, false);
        this.L0 = qebVar;
        imageReceiver.o0(nm.u / 2);
        qebVar.a = false;
        View view = new View(context);
        this.H0 = view;
        view.setBackground(aje.d0(aje.q1(0.1f, -16777216), 7, nm.M(16.0f)));
        view.setVisibility(8);
        addView(view);
    }

    @Override // om1
    public final void K(Canvas canvas) {
        super.K(canvas);
        o61 n0 = n0();
        if (n0 != null) {
            l0();
            canvas.save();
            canvas.translate((this.M / 2.0f) + this.C0, getPaddingTop() + this.D0);
            n0.o(canvas);
            canvas.restore();
        }
    }

    @Override // om1
    public final boolean U() {
        o61 n0 = n0();
        return (n0 == null || n0.M == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    @Override // z92, om1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Y() {
        float M;
        float f;
        float f2;
        float M2;
        float f3;
        o61 n0 = n0();
        if (n0 != null) {
            int textY = getTextY();
            int textHeight = getTextHeight();
            y92 y92Var = n0.a;
            RectF rectF = n0.t;
            n0.m = textY;
            xa7 xa7Var = n0.i;
            boolean z = xa7Var.D == 25;
            int t = n0.t(xa7Var);
            int i = textY + textHeight;
            float f4 = n0.f(i);
            if (n0.j) {
                int M3 = nm.M(4.0f) + i;
                int M4 = nm.M(16.0f);
                if (t > 0) {
                    M4 = (M4 << 1) + t;
                }
                int i2 = M3 + M4;
                n61 n61Var = n0.H;
                M = i2 + (n61Var == null ? 0 : nm.M(4.0f) + n61Var.d.getHeight());
            } else {
                M = (n0.H == null ? 0 : nm.M(4.0f) + r1.d.getHeight()) + (n0.n * 0.075f) + i + t + nm.M(4.0f);
            }
            n0.r = 0;
            if (n0.y != null) {
                float height = M + r11.getHeight();
                if (n0.y.getLineCount() > 1) {
                    f = 16.0f;
                    f2 = 4.0f;
                    n0.r = (n0.y.getHeight() - n0.y.getLineTop(1)) + n0.r;
                } else {
                    f = 16.0f;
                    f2 = 4.0f;
                }
                M2 = height + nm.M(z ? 6.0f : 0.0f);
                if (n0.B != null) {
                    M2 += nm.M(9.0f) + r11.getHeight();
                }
                if (n0.A != null) {
                    M2 += nm.M(24.0f);
                }
            } else {
                f = 16.0f;
                f2 = 4.0f;
                M2 = M - nm.M(12.0f);
                n0.r -= nm.M(30.0f);
            }
            n61 n61Var2 = n0.H;
            int height2 = n61Var2 == null ? 0 : n61Var2.d.getHeight();
            if (n0.H == null) {
                n0.r = 0;
            } else if (n0.B != null) {
                n0.r = g59.v(10.0f, height2, n0.r);
            } else {
                if (xa7Var.D == 18 || xa7Var.E4()) {
                    f3 = 12.0f;
                    n0.r = mq1.h(n0.M == null ? 0.0f : 10.0f, height2, n0.r);
                } else {
                    if (xa7Var.D == 30) {
                        n0.r = mq1.h(20.0f, height2, n0.r);
                    } else if (n0.D) {
                        n0.r += height2;
                    } else if (n0.H.d.getLineCount() > 2) {
                        f3 = 12.0f;
                        n0.r = ((n0.H.d.getLineCount() * (n0.H.d.getLineBottom(0) - n0.H.d.getLineTop(0))) - 2) + n0.r;
                    }
                    f3 = 12.0f;
                }
                if (n0.A != null) {
                    n0.r = nm.M(24.0f) + n0.r;
                }
                n0.r -= nm.M(z ? 14.0f : 0.0f);
                int M5 = nm.M(14.0f) + nm.M(f3) + textHeight + n0.n + n0.r;
                if (n0.M == null) {
                    float x = mq1.x((M5 - M2) - r6.getHeight(), nm.M(8.0f), 2.0f, M2);
                    if (xa7Var.E4()) {
                        x += nm.M(f2);
                    }
                    float f5 = (n0.n - n0.N) / 2.0f;
                    rectF.set(f5 - nm.M(18.0f), (x - nm.M(8.0f)) - f4, f5 + n0.N + nm.M(18.0f), ((x + n0.M.getHeight()) + nm.M(8.0f)) - f4);
                } else {
                    int M6 = n0.r - nm.M(40.0f);
                    n0.r = M6;
                    TLRPC.Message message = xa7Var.k;
                    if (message != null && (message.action instanceof cec)) {
                        n0.r = M6 - nm.M(8.0f);
                    }
                }
                if (n0.W != null) {
                    int measuredWidth = y92Var.getMeasuredWidth() << (y92Var.getMeasuredHeight() + 16);
                    n0.W.a.set(rectF);
                    n0.W.b.set(rectF);
                    if (n0.X != measuredWidth) {
                        n0.X = measuredWidth;
                        n0.W.f();
                    }
                }
                if (n0.j) {
                    n0.p = 0;
                    int M7 = nm.M(f);
                    if (t > 0) {
                        M7 = (M7 << 1) + t;
                    }
                    n0.p = M7;
                    StaticLayout staticLayout = n0.B;
                    if (staticLayout != null) {
                        M7 = g59.v(10.0f, staticLayout.getHeight(), M7);
                        n0.p = M7;
                    }
                    if (n0.A != null) {
                        M7 += nm.M(15.0f);
                        n0.p = M7;
                    }
                    int i3 = M7 + height2;
                    n0.p = i3;
                    float f6 = (n0.n - n0.N) / 2.0f;
                    if (n0.M != null) {
                        n0.q = nm.M(7.0f) + i3;
                        rectF.set(f6 - nm.M(18.0f), n0.q, f6 + n0.N + nm.M(18.0f), n0.M.getHeight() + n0.q + (nm.M(8.0f) << 1));
                        n0.p = (int) (rectF.height() + nm.M(f2) + n0.p);
                    } else if (n0.L()) {
                        rectF.set(f6 - nm.M(18.0f), n0.q, f6 + n0.N + nm.M(18.0f), nm.M(17.0f) + n0.q + (nm.M(8.0f) << 1));
                        n0.p = nm.M(17.0f) + n0.p;
                    }
                    n0.p = nm.M(15.0f) + n0.p;
                }
                rectF.inset(nm.M(5.0f), nm.M(1.0f));
            }
            f3 = 12.0f;
            if (n0.A != null) {
            }
            n0.r -= nm.M(z ? 14.0f : 0.0f);
            int M52 = nm.M(14.0f) + nm.M(f3) + textHeight + n0.n + n0.r;
            if (n0.M == null) {
            }
            if (n0.W != null) {
            }
            if (n0.j) {
            }
            rectF.inset(nm.M(5.0f), nm.M(1.0f));
        }
        return super.Y();
    }

    @Override // z92, om1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        o61 n0 = n0();
        if (!z || n0 == null) {
            return false;
        }
        return n0.g((((float) this.M) / 2.0f) + this.C0, this.D0 + ((float) getPaddingTop()), motionEvent);
    }

    @Override // om1
    public final void c0() {
        o61 n0 = n0();
        if (n0 != null) {
            xa7 xa7Var = n0.i;
            int z = h50.z(64.0f, (nm.q.y - a.getCurrentActionBarHeight()) - nm.m, (int) (nm.S1() ? nm.S0() * 0.6f : (nm.q.x * 0.62f) - nm.M(34.0f)));
            n0.n = z;
            int w = (int) (n0.w(xa7Var) * z);
            n0.n = w;
            n0.o = w - nm.M(106.0f);
            n0.T(xa7Var);
            n0.e.o0(n0.u());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.H0) {
            return super.drawChild(canvas, view, j);
        }
        float a = this.e.a(0.02f);
        canvas.save();
        canvas.scale(a, a, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // z92, om1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    public l61 getBounce() {
        return this.e;
    }

    @Override // z92, om1, cr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // z92, om1
    public oa7 getCurrentPosition() {
        return null;
    }

    public Paint getDimPaint() {
        if (this.q0 > 0.0f) {
            return this.r0;
        }
        return null;
    }

    @Override // z92, om1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // om1
    public ImageReceiver getPhotoImage() {
        return this.J0;
    }

    @Override // z92, om1, cr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // om1
    public final boolean i0() {
        o61 n0 = n0();
        return n0 != null && n0.S();
    }

    @Override // z92
    public final o8 k0(xa7 xa7Var, boolean z) {
        o61 o61Var = this.I0;
        if (o61Var != null) {
            return o61Var;
        }
        o61 m0 = m0();
        this.I0 = m0;
        return m0;
    }

    @Override // z92
    public final void l0() {
        super.l0();
        o61 n0 = n0();
        if (n0 != null) {
            float f = this.C0;
            float f2 = this.D0;
            n0.k = f;
            n0.l = f2;
        }
    }

    public abstract o61 m0();

    public final o61 n0() {
        if (this.B0 != null) {
            return this.I0;
        }
        return null;
    }

    @Override // z92, om1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J0.H();
    }

    @Override // z92, om1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.J();
        this.L0.g();
    }

    @Override // om1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o61 n0 = n0();
        if (n0 != null) {
            l0();
            RectF rectF = n0.t;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = getPaddingTop() + this.D0;
            this.H0.layout((int) (rectF.left + f), (int) (rectF.top + paddingTop), (int) (rectF.right + f), (int) (rectF.bottom + paddingTop));
        }
    }

    @Override // z92, om1
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        ImageReceiver imageReceiver = this.J0;
        imageReceiver.M(0);
        imageReceiver.e();
        super.u(xa7Var, z, z2);
        o61 n0 = n0();
        this.H0.setVisibility(n0 != null ? 0 : 8);
        if (n0 == null) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.e0(null);
            return;
        }
        if (n0.i != xa7Var) {
            n0.a0 = null;
        }
        n0.i = xa7Var;
        n0.j = n0.F(xa7Var);
        n0.f0 = false;
        n61 n61Var = n0.H;
        if (n61Var != null && z2) {
            nn.release(n61Var.i.a, n61Var.h);
            n0.H = null;
            n0.C = false;
        }
        n0.P(xa7Var, z2);
    }

    @Override // om1
    public final void v(CharSequence charSequence) {
        o61 n0 = n0();
        if (n0 != null) {
            n0.l(charSequence);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        o61 o61Var = this.I0;
        return (o61Var != null && o61Var.U(drawable)) || super.verifyDrawable(drawable);
    }
}
