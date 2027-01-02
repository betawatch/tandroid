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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zb5 extends FrameLayout implements xue, qd5 {
    public int H;
    public final TextPaint I;
    public final ti1 J;
    public float K;
    public boolean L;
    public rd5 M;
    public final yd5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ ac5 T;
    public final md0 a;
    public w8d b;
    public jlb c;
    public final vf0 d;
    public long e;
    public kc2 f;
    public pwb h;
    public final Paint n;
    public final Paint r;
    public float s;
    public uc5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb5(ac5 ac5Var, Context context) {
        super(context);
        this.T = ac5Var;
        md0 md0Var = new md0((ave) null);
        this.a = md0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new yd5(pm.M(26.0f), pm.M(29.0f));
        md0Var.s((int) (pm.M(18.0f) / 1.15f));
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.setRoundRadius(pm.M(20.0f));
        addView(vf0Var, f2i.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(eve.v0(null, eve.ch, false));
        paint2.setColor(eve.v0(null, eve.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(2.0f));
        textPaint.setColor(-1);
        ti1 ti1Var = new ti1((byte) 3, context, this);
        this.J = ti1Var;
        ti1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ti1Var, f2i.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // qd5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        ac5 ac5Var = this.T;
        vb5 vb5Var = ac5Var.r;
        if (vb5Var.L) {
            return;
        }
        uc5 uc5Var = this.w;
        if (z) {
            if (uc5Var == null) {
                this.w = uc5.c(ac5Var.h, ac5Var.n, null, this, null, this.f, ac5Var.c, vb5Var);
            }
        } else {
            if (uc5Var != null) {
                uc5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = qm8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, pm.M(22.0f) + E, pm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, pm.M(53.0f));
            ti1 ti1Var = this.J;
            if (ti1Var.getDrawable() != null) {
                ti1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ti1Var.draw(canvas);
                ti1Var.getDrawable().setAlpha(jq7.d4);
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
        uc5 uc5Var = this.w;
        if (uc5Var != null && !uc5Var.b && !uc5Var.r && uc5Var.w && uc5Var.a.d.c.S && uc5Var.getAlpha() == 1.0f && !this.T.r.u4) {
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
        vf0 vf0Var = this.d;
        float x = vf0Var.getX() + (vf0Var.getMeasuredWidth() / 2);
        float y = vf0Var.getY() + (vf0Var.getMeasuredHeight() / 2);
        yd5 yd5Var = this.N;
        yd5Var.f();
        yd5Var.a(x, y, canvas, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (pm.M(46.0f) / pm.M(40.0f)));
        vf0Var.setScaleX(yd5Var.b() * M);
        vf0Var.setScaleY(yd5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(kc2 kc2Var, pwb pwbVar) {
        this.f = kc2Var;
        this.h = pwbVar;
        long j = this.e;
        long G1 = n57.G1(pwbVar.peer);
        this.e = G1;
        ac5 ac5Var = this.T;
        int i = ac5Var.d;
        vf0 vf0Var = this.d;
        md0 md0Var = this.a;
        if (G1 > 0) {
            w8d b2 = rd7.w1(l5.a(i).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            md0Var.p(b2);
            this.y = hif.k(this.b, true);
            vf0Var.getImageReceiver().d = i;
            vf0Var.m(vo5.l(yhf.w0, 1, this.b), "50_50", md0Var, this.b);
        } else {
            jlb O0 = rd7.w1(l5.a(i).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            md0Var.o(O0);
            jlb jlbVar = this.c;
            if (jlbVar != null) {
                this.y = jlbVar.title;
                vf0Var.getImageReceiver().d = i;
                vf0Var.m(vo5.a(1, this.c), "50_50", md0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        ha5 ha5Var = ac5Var.n;
        if (kc2Var == null) {
            boolean z3 = ha5Var.d == n57.G1(pwbVar.peer);
            this.L = z3;
            z = z3;
        } else {
            kc2 kc2Var2 = ha5Var.e;
            if (kc2Var2 != null) {
                z = kc2Var2.equals(kc2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        rd5 rd5Var = this.M;
        if (rd5Var != null) {
            rd5Var.h = pwbVar;
            rd5Var.c(z2);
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
        rd5 rd5Var = this.M;
        if (rd5Var == null) {
            return;
        }
        rd5Var.c(z);
        rd5 rd5Var2 = this.M;
        if (rd5Var2.k) {
            v03 = eve.v0(null, eve.bh, false);
        } else {
            if (!rd5Var2.e) {
                v0 = eve.v0(null, eve.Wg, false);
                v02 = eve.v0(null, eve.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new yb5(this, i, v0, i2, v02, (byte) 0));
                    this.R.addListener(new nx0(this, v0, v02, (byte) 1));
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
                this.N.d(im2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = eve.v0(null, eve.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public vf0 getAvatarImageView() {
        return this.d;
    }

    public pwb getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public uc5 getRenderer() {
        return this.w;
    }

    public kc2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        uc5 uc5Var = this.w;
        if (uc5Var != null) {
            uc5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        rd5 rd5Var;
        super.onAttachedToWindow();
        ac5 ac5Var = this.T;
        vb5 vb5Var = ac5Var.r;
        if (ac5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (vb5Var.k4.size() > 0) {
            rd5Var = (rd5) vd4.o(1, vb5Var.k4);
            this.M = rd5Var;
        } else {
            rd5Var = new rd5();
            this.M = rd5Var;
        }
        rd5Var.g = this;
        rd5Var.c = this.J;
        rd5Var.c(false);
        rd5 rd5Var2 = this.M;
        rd5Var2.h = this.h;
        rd5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        yd5 yd5Var = this.N;
        yd5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        yd5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        rd5 rd5Var = this.M;
        if (rd5Var != null) {
            this.T.r.k4.add(rd5Var);
            rd5 rd5Var2 = this.M;
            rd5Var2.c = null;
            rd5Var2.c(false);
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
        rd5 rd5Var = this.M;
        if (rd5Var != null) {
            rd5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            vf0 vf0Var = this.d;
            if (f == 1.0f) {
                vf0Var.setTranslationY(0.0f);
                vf0Var.setScaleX(1.0f);
                vf0Var.setScaleY(1.0f);
                paint.setAlpha(jq7.d4);
                invalidate();
                uc5 uc5Var = this.w;
                if (uc5Var != null) {
                    uc5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((pm.M(46.0f) / pm.M(40.0f)) * f2);
            vf0Var.setTranslationY((-(((vf0Var.getMeasuredHeight() / 2.0f) + vf0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            vf0Var.setScaleX(M);
            vf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            uc5 uc5Var2 = this.w;
            if (uc5Var2 != null) {
                uc5Var2.invalidate();
            }
        }
    }

    public void setRenderer(uc5 uc5Var) {
        this.w = uc5Var;
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.n.setColor(eve.v0(null, eve.ch, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
