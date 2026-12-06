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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yd5 extends FrameLayout implements kvb, zf5 {
    public int E;
    public final TextPaint F;
    public final kj1 G;
    public float H;
    public boolean I;
    public ag5 J;
    public final hg5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ zd5 Q;
    public final uc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final gf0 d;
    public long e;
    public re2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public te5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(zd5 zd5Var, Context context) {
        super(context);
        this.Q = zd5Var;
        uc0 uc0Var = new uc0((nvb) null);
        this.a = uc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new hg5(ul.M(26.0f), ul.M(29.0f));
        uc0Var.s((int) (ul.M(18.0f) / 1.15f));
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var, n0f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(svb.x0(null, svb.ih, false));
        paint2.setColor(svb.x0(null, svb.fh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ul.M(2.0f));
        textPaint.setColor(-1);
        kj1 kj1Var = new kj1((byte) 2, context, this);
        this.G = kj1Var;
        kj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(kj1Var, n0f.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // zf5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        zd5 zd5Var = this.Q;
        td5 td5Var = zd5Var.r;
        if (td5Var.I) {
            return;
        }
        te5 te5Var = this.w;
        if (z) {
            if (te5Var == null) {
                this.w = te5.c(zd5Var.h, zd5Var.n, null, this, null, this.f, zd5Var.c, td5Var);
            }
        } else {
            if (te5Var != null) {
                te5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = er8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, ul.M(22.0f) + E, ul.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, ul.M(53.0f));
            kj1 kj1Var = this.G;
            if (kj1Var.getDrawable() != null) {
                kj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                kj1Var.draw(canvas);
                kj1Var.getDrawable().setAlpha(yt7.d4);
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
        boolean z = this.I;
        if (z) {
            float f = this.H;
            if (f != 1.0f) {
                float f2 = f + 0.10666667f;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                } else {
                    invalidate();
                }
                setSelectedProgress(f2);
                if (this.H <= 0.0f) {
                    float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
                    RectF rectF = ul.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), paint);
                    return;
                }
                return;
            }
        }
        if (!z) {
            float f3 = this.H;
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
        if (this.H <= 0.0f) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        te5 te5Var = this.w;
        if (te5Var != null && !te5Var.b && !te5Var.r && te5Var.w && te5Var.a.d.c.P && te5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = ul.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), this.n);
            d(canvas);
        }
        gf0 gf0Var = this.d;
        float x = gf0Var.getX() + (gf0Var.getMeasuredWidth() / 2);
        float y = gf0Var.getY() + (gf0Var.getMeasuredHeight() / 2);
        hg5 hg5Var = this.K;
        hg5Var.f();
        hg5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (ul.M(46.0f) / ul.M(40.0f)));
        gf0Var.setScaleX(hg5Var.b() * M);
        gf0Var.setScaleY(hg5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(re2 re2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = re2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long C1 = k97.C1(groupCallParticipant.peer);
        this.e = C1;
        zd5 zd5Var = this.Q;
        int i = zd5Var.d;
        gf0 gf0Var = this.d;
        uc0 uc0Var = this.a;
        if (C1 > 0) {
            TLRPC.User X1 = qh7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            uc0Var.q(X1);
            this.y = ijc.k(this.b, true);
            gf0Var.getImageReceiver().d = i;
            gf0Var.n(sr5.l(uic.t0, 1, this.b), "50_50", uc0Var, this.b);
        } else {
            TLRPC.Chat M0 = qh7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            uc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                gf0Var.getImageReceiver().d = i;
                gf0Var.n(sr5.a(1, this.c), "50_50", uc0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        ob5 ob5Var = zd5Var.n;
        if (re2Var == null) {
            boolean z3 = ob5Var.d == k97.C1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            re2 re2Var2 = ob5Var.e;
            if (re2Var2 != null) {
                z = re2Var2.equals(re2Var);
                this.I = z;
            } else {
                this.I = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        ag5 ag5Var = this.J;
        if (ag5Var != null) {
            ag5Var.h = groupCallParticipant;
            ag5Var.c(z2);
            f(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(boolean z) {
        int x0;
        int x02;
        int x03;
        ag5 ag5Var = this.J;
        if (ag5Var == null) {
            return;
        }
        ag5Var.c(z);
        ag5 ag5Var2 = this.J;
        if (ag5Var2.k) {
            x03 = svb.x0(null, svb.hh, false);
        } else {
            if (!ag5Var2.e) {
                x0 = svb.x0(null, svb.ch, false);
                x02 = svb.x0(null, svb.eh, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new xd5(this, i, x0, i2, x02, (byte) 0));
                    this.O.addListener(new px0(this, x0, x02, (byte) 1));
                    this.O.start();
                    return;
                }
                ValueAnimator valueAnimator = this.O;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.O.cancel();
                }
                this.M = x0;
                this.N = x02;
                this.G.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                this.F.setColor(this.M);
                this.r.setColor(x02);
                this.K.d(qo2.o(x02, 38));
                invalidate();
                return;
            }
            x03 = svb.x0(null, svb.fh, false);
        }
        x0 = x03;
        x02 = x0;
        if (!z) {
        }
    }

    public gf0 getAvatarImageView() {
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

    public te5 getRenderer() {
        return this.w;
    }

    public re2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        te5 te5Var = this.w;
        if (te5Var != null) {
            te5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ag5 ag5Var;
        super.onAttachedToWindow();
        zd5 zd5Var = this.Q;
        td5 td5Var = zd5Var.r;
        if (zd5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (td5Var.h4.size() > 0) {
            ag5Var = (ag5) xg4.l(1, td5Var.h4);
            this.J = ag5Var;
        } else {
            ag5Var = new ag5();
            this.J = ag5Var;
        }
        ag5Var.g = this;
        ag5Var.c = this.G;
        ag5Var.c(false);
        ag5 ag5Var2 = this.J;
        ag5Var2.h = this.h;
        ag5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        hg5 hg5Var = this.K;
        hg5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        hg5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        ag5 ag5Var = this.J;
        if (ag5Var != null) {
            this.Q.r.h4.add(ag5Var);
            ag5 ag5Var2 = this.J;
            ag5Var2.c = null;
            ag5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = ul.M(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(ul.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ag5 ag5Var = this.J;
        if (ag5Var != null) {
            ag5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            gf0 gf0Var = this.d;
            if (f == 1.0f) {
                gf0Var.setTranslationY(0.0f);
                gf0Var.setScaleX(1.0f);
                gf0Var.setScaleY(1.0f);
                paint.setAlpha(yt7.d4);
                invalidate();
                te5 te5Var = this.w;
                if (te5Var != null) {
                    te5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((ul.M(46.0f) / ul.M(40.0f)) * f2);
            gf0Var.setTranslationY((-(((gf0Var.getMeasuredHeight() / 2.0f) + gf0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            gf0Var.setScaleX(M);
            gf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            te5 te5Var2 = this.w;
            if (te5Var2 != null) {
                te5Var2.invalidate();
            }
        }
    }

    public void setRenderer(te5 te5Var) {
        this.w = te5Var;
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.n.setColor(svb.x0(null, svb.ih, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
