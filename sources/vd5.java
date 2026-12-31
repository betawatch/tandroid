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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vd5 extends FrameLayout implements tue, mf5 {
    public int H;
    public final TextPaint I;
    public final aj1 J;
    public float K;
    public boolean L;
    public nf5 M;
    public final uf5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ wd5 T;
    public final nd0 a;
    public s8d b;
    public iqb c;
    public final wf0 d;
    public long e;
    public fd2 f;
    public xyb h;
    public final Paint n;
    public final Paint r;
    public float s;
    public qe5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(wd5 wd5Var, Context context) {
        super(context);
        this.T = wd5Var;
        nd0 nd0Var = new nd0((wue) null);
        this.a = nd0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new uf5(pm.M(26.0f), pm.M(29.0f));
        nd0Var.s((int) (pm.M(18.0f) / 1.15f));
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var, g2i.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(ave.v0(null, ave.ch, false));
        paint2.setColor(ave.v0(null, ave.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(2.0f));
        textPaint.setColor(-1);
        aj1 aj1Var = new aj1((byte) 3, context, this);
        this.J = aj1Var;
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(aj1Var, g2i.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // mf5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        wd5 wd5Var = this.T;
        rd5 rd5Var = wd5Var.r;
        if (rd5Var.L) {
            return;
        }
        qe5 qe5Var = this.w;
        if (z) {
            if (qe5Var == null) {
                this.w = qe5.c(wd5Var.h, wd5Var.n, null, this, null, this.f, wd5Var.c, rd5Var);
            }
        } else {
            if (qe5Var != null) {
                qe5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = qp8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, pm.M(22.0f) + E, pm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, pm.M(53.0f));
            aj1 aj1Var = this.J;
            if (aj1Var.getDrawable() != null) {
                aj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                aj1Var.draw(canvas);
                aj1Var.getDrawable().setAlpha(ws7.d4);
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
                    RectF rectF = pm.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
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
        qe5 qe5Var = this.w;
        if (qe5Var != null && !qe5Var.b && !qe5Var.r && qe5Var.w && qe5Var.a.d.c.S && qe5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = pm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), this.n);
            d(canvas);
        }
        wf0 wf0Var = this.d;
        float x = wf0Var.getX() + (wf0Var.getMeasuredWidth() / 2);
        float y = wf0Var.getY() + (wf0Var.getMeasuredHeight() / 2);
        uf5 uf5Var = this.N;
        uf5Var.f();
        uf5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (pm.M(46.0f) / pm.M(40.0f)));
        wf0Var.setScaleX(uf5Var.b() * M);
        wf0Var.setScaleY(uf5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(fd2 fd2Var, xyb xybVar) {
        this.f = fd2Var;
        this.h = xybVar;
        long j = this.e;
        long G1 = z77.G1(xybVar.peer);
        this.e = G1;
        wd5 wd5Var = this.T;
        int i = wd5Var.d;
        wf0 wf0Var = this.d;
        nd0 nd0Var = this.a;
        if (G1 > 0) {
            s8d b2 = gg7.w1(l5.a(i).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            nd0Var.p(b2);
            this.y = iif.k(this.b, true);
            wf0Var.getImageReceiver().d = i;
            wf0Var.n(tq5.l(zhf.w0, 1, this.b), "50_50", nd0Var, this.b);
        } else {
            iqb O0 = gg7.w1(l5.a(i).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            nd0Var.o(O0);
            iqb iqbVar = this.c;
            if (iqbVar != null) {
                this.y = iqbVar.title;
                wf0Var.getImageReceiver().d = i;
                wf0Var.n(tq5.a(1, this.c), "50_50", nd0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        dc5 dc5Var = wd5Var.n;
        if (fd2Var == null) {
            boolean z3 = dc5Var.d == z77.G1(xybVar.peer);
            this.L = z3;
            z = z3;
        } else {
            fd2 fd2Var2 = dc5Var.e;
            if (fd2Var2 != null) {
                z = fd2Var2.equals(fd2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        nf5 nf5Var = this.M;
        if (nf5Var != null) {
            nf5Var.h = xybVar;
            nf5Var.c(z2);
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
        nf5 nf5Var = this.M;
        if (nf5Var == null) {
            return;
        }
        nf5Var.c(z);
        nf5 nf5Var2 = this.M;
        if (nf5Var2.k) {
            v03 = ave.v0(null, ave.bh, false);
        } else {
            if (!nf5Var2.e) {
                v0 = ave.v0(null, ave.Wg, false);
                v02 = ave.v0(null, ave.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new ud5(this, i, v0, i2, v02, (byte) 0));
                    this.R.addListener(new rx0(this, v0, v02, (byte) 1));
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
                this.N.d(en2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = ave.v0(null, ave.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public wf0 getAvatarImageView() {
        return this.d;
    }

    public xyb getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public qe5 getRenderer() {
        return this.w;
    }

    public fd2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        qe5 qe5Var = this.w;
        if (qe5Var != null) {
            qe5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        nf5 nf5Var;
        super.onAttachedToWindow();
        wd5 wd5Var = this.T;
        rd5 rd5Var = wd5Var.r;
        if (wd5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (rd5Var.k4.size() > 0) {
            nf5Var = (nf5) of4.o(1, rd5Var.k4);
            this.M = nf5Var;
        } else {
            nf5Var = new nf5();
            this.M = nf5Var;
        }
        nf5Var.g = this;
        nf5Var.c = this.J;
        nf5Var.c(false);
        nf5 nf5Var2 = this.M;
        nf5Var2.h = this.h;
        nf5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        uf5 uf5Var = this.N;
        uf5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        uf5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        nf5 nf5Var = this.M;
        if (nf5Var != null) {
            this.T.r.k4.add(nf5Var);
            nf5 nf5Var2 = this.M;
            nf5Var2.c = null;
            nf5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = pm.M(12.0f);
        TextPaint textPaint = this.I;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(pm.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        nf5 nf5Var = this.M;
        if (nf5Var != null) {
            nf5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            wf0 wf0Var = this.d;
            if (f == 1.0f) {
                wf0Var.setTranslationY(0.0f);
                wf0Var.setScaleX(1.0f);
                wf0Var.setScaleY(1.0f);
                paint.setAlpha(ws7.d4);
                invalidate();
                qe5 qe5Var = this.w;
                if (qe5Var != null) {
                    qe5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((pm.M(46.0f) / pm.M(40.0f)) * f2);
            wf0Var.setTranslationY((-(((wf0Var.getMeasuredHeight() / 2.0f) + wf0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            wf0Var.setScaleX(M);
            wf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            qe5 qe5Var2 = this.w;
            if (qe5Var2 != null) {
                qe5Var2.invalidate();
            }
        }
    }

    public void setRenderer(qe5 qe5Var) {
        this.w = qe5Var;
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.n.setColor(ave.v0(null, ave.ch, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
