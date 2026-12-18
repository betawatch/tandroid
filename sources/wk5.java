// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wk5 extends FrameLayout implements c6c, wm5 {
    public int H;
    public final TextPaint I;
    public final ik1 J;
    public float K;
    public boolean L;
    public xm5 M;
    public final en5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ xk5 T;
    public final ld0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final xf0 d;
    public long e;
    public cg2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public rl5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk5(xk5 xk5Var, Context context) {
        super(context);
        this.T = xk5Var;
        ld0 ld0Var = new ld0((f6c) null);
        this.a = ld0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new en5(cm.M(26.0f), cm.M(29.0f));
        ld0Var.s((int) (cm.M(18.0f) / 1.15f));
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.setRoundRadius(cm.M(20.0f));
        addView(xf0Var, zdf.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(j6c.v0(null, j6c.ch, false));
        paint2.setColor(j6c.v0(null, j6c.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cm.M(2.0f));
        textPaint.setColor(-1);
        ik1 ik1Var = new ik1((byte) 2, context, this);
        this.J = ik1Var;
        ik1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ik1Var, zdf.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // wm5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        xk5 xk5Var = this.T;
        rk5 rk5Var = xk5Var.r;
        if (rk5Var.L) {
            return;
        }
        rl5 rl5Var = this.w;
        if (z) {
            if (rl5Var == null) {
                this.w = rl5.c(xk5Var.h, xk5Var.n, null, this, null, this.f, xk5Var.c, rk5Var);
            }
        } else {
            if (rl5Var != null) {
                rl5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = wz8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, cm.M(22.0f) + E, cm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, cm.M(53.0f));
            ik1 ik1Var = this.J;
            if (ik1Var.getDrawable() != null) {
                ik1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ik1Var.draw(canvas);
                ik1Var.getDrawable().setAlpha(v18.d4);
            }
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas) {
        boolean z = this.L;
        if (z) {
            float f = this.K;
            if (f != 1.0f) {
                float f2 = f + 0.10666667f;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                } else {
                    invalidate();
                }
                setSelectedProgress(f2);
                if (this.K <= 0.0f) {
                    float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
                    RectF rectF = cm.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), paint);
                    return;
                }
                return;
            }
        }
        if (!z) {
            float f3 = this.K;
            if (f3 != 0.0f) {
                float f4 = f3 - 0.10666667f;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                } else {
                    invalidate();
                }
                setSelectedProgress(f4);
            }
        }
        if (this.K <= 0.0f) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rl5 rl5Var = this.w;
        if (rl5Var != null && !rl5Var.b && !rl5Var.r && rl5Var.w && rl5Var.a.d.c.S && rl5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = cm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), this.n);
            d(canvas);
        }
        xf0 xf0Var = this.d;
        float x = xf0Var.getX() + (xf0Var.getMeasuredWidth() / 2);
        float y = xf0Var.getY() + (xf0Var.getMeasuredHeight() / 2);
        en5 en5Var = this.N;
        en5Var.f();
        en5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (cm.M(46.0f) / cm.M(40.0f)));
        xf0Var.setScaleX(en5Var.b() * M);
        xf0Var.setScaleY(en5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(cg2 cg2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = cg2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long C1 = ug7.C1(groupCallParticipant.peer);
        this.e = C1;
        xk5 xk5Var = this.T;
        int i = xk5Var.d;
        xf0 xf0Var = this.d;
        ld0 ld0Var = this.a;
        if (C1 > 0) {
            TLRPC.User X1 = ep7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            ld0Var.q(X1);
            this.y = muc.k(this.b, true);
            xf0Var.getImageReceiver().d = i;
            xf0Var.m(qy5.l(ztc.w0, 1, this.b), "50_50", ld0Var, this.b);
        } else {
            TLRPC.Chat M0 = ep7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            ld0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                xf0Var.getImageReceiver().d = i;
                xf0Var.m(qy5.a(1, this.c), "50_50", ld0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        mi5 mi5Var = xk5Var.n;
        if (cg2Var == null) {
            boolean z3 = mi5Var.d == ug7.C1(groupCallParticipant.peer);
            this.L = z3;
            z = z3;
        } else {
            cg2 cg2Var2 = mi5Var.e;
            if (cg2Var2 != null) {
                z = cg2Var2.equals(cg2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        xm5 xm5Var = this.M;
        if (xm5Var != null) {
            xm5Var.h = groupCallParticipant;
            xm5Var.c(z2);
            f(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(boolean z) {
        int v0;
        int v02;
        int v03;
        xm5 xm5Var = this.M;
        if (xm5Var == null) {
            return;
        }
        xm5Var.c(z);
        xm5 xm5Var2 = this.M;
        if (xm5Var2.k) {
            v03 = j6c.v0(null, j6c.bh, false);
        } else {
            if (!xm5Var2.e) {
                v0 = j6c.v0(null, j6c.Wg, false);
                v02 = j6c.v0(null, j6c.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new vk5(this, i, v0, i2, v02, (byte) 0));
                    this.R.addListener(new iy0(this, v0, v02, (byte) 1));
                    this.R.start();
                    return;
                }
                ValueAnimator valueAnimator = this.R;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.R.cancel();
                }
                this.P = v0;
                this.Q = v02;
                this.J.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                this.I.setColor(this.P);
                this.r.setColor(v02);
                this.N.d(lq2.o(v02, 38));
                invalidate();
                return;
            }
            v03 = j6c.v0(null, j6c.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public xf0 getAvatarImageView() {
        return this.d;
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public rl5 getRenderer() {
        return this.w;
    }

    public cg2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        rl5 rl5Var = this.w;
        if (rl5Var != null) {
            rl5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        xm5 xm5Var;
        super.onAttachedToWindow();
        xk5 xk5Var = this.T;
        rk5 rk5Var = xk5Var.r;
        if (xk5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (rk5Var.k4.size() > 0) {
            xm5Var = (xm5) nk4.n(1, rk5Var.k4);
            this.M = xm5Var;
        } else {
            xm5Var = new xm5();
            this.M = xm5Var;
        }
        xm5Var.g = this;
        xm5Var.c = this.J;
        xm5Var.c(false);
        xm5 xm5Var2 = this.M;
        xm5Var2.h = this.h;
        xm5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        en5 en5Var = this.N;
        en5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        en5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        xm5 xm5Var = this.M;
        if (xm5Var != null) {
            this.T.r.k4.add(xm5Var);
            xm5 xm5Var2 = this.M;
            xm5Var2.c = null;
            xm5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = cm.M(12.0f);
        TextPaint textPaint = this.I;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(cm.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        xm5 xm5Var = this.M;
        if (xm5Var != null) {
            xm5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            xf0 xf0Var = this.d;
            if (f == 1.0f) {
                xf0Var.setTranslationY(0.0f);
                xf0Var.setScaleX(1.0f);
                xf0Var.setScaleY(1.0f);
                paint.setAlpha(v18.d4);
                invalidate();
                rl5 rl5Var = this.w;
                if (rl5Var != null) {
                    rl5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((cm.M(46.0f) / cm.M(40.0f)) * f2);
            xf0Var.setTranslationY((-(((xf0Var.getMeasuredHeight() / 2.0f) + xf0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            xf0Var.setScaleX(M);
            xf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            rl5 rl5Var2 = this.w;
            if (rl5Var2 != null) {
                rl5Var2.invalidate();
            }
        }
    }

    public void setRenderer(rl5 rl5Var) {
        this.w = rl5Var;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.n.setColor(j6c.v0(null, j6c.ch, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
