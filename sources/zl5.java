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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zl5 extends FrameLayout implements w6c, zn5 {
    public int H;
    public final TextPaint I;
    public final fl1 J;
    public float K;
    public boolean L;
    public ao5 M;
    public final ho5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ am5 T;
    public final le0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final yg0 d;
    public long e;
    public eh2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public um5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl5(am5 am5Var, Context context) {
        super(context);
        this.T = am5Var;
        le0 le0Var = new le0((z6c) null);
        this.a = le0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new ho5(cn.M(26.0f), cn.M(29.0f));
        le0Var.s((int) (cn.M(18.0f) / 1.15f));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var, eff.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(d7c.v0(null, d7c.ch, false));
        paint2.setColor(d7c.v0(null, d7c.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cn.M(2.0f));
        textPaint.setColor(-1);
        fl1 fl1Var = new fl1((byte) 2, context, this);
        this.J = fl1Var;
        fl1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fl1Var, eff.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // zn5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        am5 am5Var = this.T;
        ul5 ul5Var = am5Var.r;
        if (ul5Var.L) {
            return;
        }
        um5 um5Var = this.w;
        if (z) {
            if (um5Var == null) {
                this.w = um5.c(am5Var.h, am5Var.n, null, this, null, this.f, am5Var.c, ul5Var);
            }
        } else {
            if (um5Var != null) {
                um5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = k09.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, cn.M(22.0f) + E, cn.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, cn.M(53.0f));
            fl1 fl1Var = this.J;
            if (fl1Var.getDrawable() != null) {
                fl1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                fl1Var.draw(canvas);
                fl1Var.getDrawable().setAlpha(v28.d4);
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
                    RectF rectF = cn.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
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
        um5 um5Var = this.w;
        if (um5Var != null && !um5Var.b && !um5Var.r && um5Var.w && um5Var.a.d.c.S && um5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = cn.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), this.n);
            d(canvas);
        }
        yg0 yg0Var = this.d;
        float x = yg0Var.getX() + (yg0Var.getMeasuredWidth() / 2);
        float y = yg0Var.getY() + (yg0Var.getMeasuredHeight() / 2);
        ho5 ho5Var = this.N;
        ho5Var.f();
        ho5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (cn.M(46.0f) / cn.M(40.0f)));
        yg0Var.setScaleX(ho5Var.b() * M);
        yg0Var.setScaleY(ho5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(eh2 eh2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = eh2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = qh7.F1(groupCallParticipant.peer);
        this.e = F1;
        am5 am5Var = this.T;
        int i = am5Var.d;
        yg0 yg0Var = this.d;
        le0 le0Var = this.a;
        if (F1 > 0) {
            TLRPC.User b2 = cq7.w1(k5.a(i).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            le0Var.q(b2);
            this.y = lvc.k(this.b, true);
            yg0Var.getImageReceiver().d = i;
            yg0Var.m(tz5.l(yuc.w0, 1, this.b), "50_50", le0Var, this.b);
        } else {
            TLRPC.Chat O0 = cq7.w1(k5.a(i).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            le0Var.p(O0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                yg0Var.getImageReceiver().d = i;
                yg0Var.m(tz5.a(1, this.c), "50_50", le0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        pj5 pj5Var = am5Var.n;
        if (eh2Var == null) {
            boolean z3 = pj5Var.d == qh7.F1(groupCallParticipant.peer);
            this.L = z3;
            z = z3;
        } else {
            eh2 eh2Var2 = pj5Var.e;
            if (eh2Var2 != null) {
                z = eh2Var2.equals(eh2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        ao5 ao5Var = this.M;
        if (ao5Var != null) {
            ao5Var.h = groupCallParticipant;
            ao5Var.c(z2);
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
        ao5 ao5Var = this.M;
        if (ao5Var == null) {
            return;
        }
        ao5Var.c(z);
        ao5 ao5Var2 = this.M;
        if (ao5Var2.k) {
            v03 = d7c.v0(null, d7c.bh, false);
        } else {
            if (!ao5Var2.e) {
                v0 = d7c.v0(null, d7c.Wg, false);
                v02 = d7c.v0(null, d7c.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new yl5(this, i, v0, i2, v02, (byte) 0));
                    this.R.addListener(new gz0(this, v0, v02, (byte) 1));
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
                this.N.d(mr2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = d7c.v0(null, d7c.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public yg0 getAvatarImageView() {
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

    public um5 getRenderer() {
        return this.w;
    }

    public eh2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        um5 um5Var = this.w;
        if (um5Var != null) {
            um5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ao5 ao5Var;
        super.onAttachedToWindow();
        am5 am5Var = this.T;
        ul5 ul5Var = am5Var.r;
        if (am5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (ul5Var.k4.size() > 0) {
            ao5Var = (ao5) pl4.n(1, ul5Var.k4);
            this.M = ao5Var;
        } else {
            ao5Var = new ao5();
            this.M = ao5Var;
        }
        ao5Var.g = this;
        ao5Var.c = this.J;
        ao5Var.c(false);
        ao5 ao5Var2 = this.M;
        ao5Var2.h = this.h;
        ao5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        ho5 ho5Var = this.N;
        ho5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        ho5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        ao5 ao5Var = this.M;
        if (ao5Var != null) {
            this.T.r.k4.add(ao5Var);
            ao5 ao5Var2 = this.M;
            ao5Var2.c = null;
            ao5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = cn.M(12.0f);
        TextPaint textPaint = this.I;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(cn.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ao5 ao5Var = this.M;
        if (ao5Var != null) {
            ao5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            yg0 yg0Var = this.d;
            if (f == 1.0f) {
                yg0Var.setTranslationY(0.0f);
                yg0Var.setScaleX(1.0f);
                yg0Var.setScaleY(1.0f);
                paint.setAlpha(v28.d4);
                invalidate();
                um5 um5Var = this.w;
                if (um5Var != null) {
                    um5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((cn.M(46.0f) / cn.M(40.0f)) * f2);
            yg0Var.setTranslationY((-(((yg0Var.getMeasuredHeight() / 2.0f) + yg0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            yg0Var.setScaleX(M);
            yg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            um5 um5Var2 = this.w;
            if (um5Var2 != null) {
                um5Var2.invalidate();
            }
        }
    }

    public void setRenderer(um5 um5Var) {
        this.w = um5Var;
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.n.setColor(d7c.v0(null, d7c.ch, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
