// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xgf extends View {
    public final TextPaint H;
    public km9 I;
    public ValueAnimator J;
    public float K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public CharSequence P;
    public int Q;
    public short R;
    public q33 S;
    public float T;
    public int U;
    public boolean V;
    public StaticLayout W;
    public int a;
    public StaticLayout a0;
    public String b;
    public StaticLayout b0;
    public int c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final RectF f;
    public float f0;
    public int h;
    public int n;
    public Drawable r;
    public StaticLayout s;
    public Drawable w;
    public StaticLayout x;
    public int y;

    public xgf(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new Paint(1);
        this.f = new RectF();
        TextPaint textPaint2 = new TextPaint(1);
        this.H = textPaint2;
        this.K = 1.0f;
        this.Q = eve.mf;
        this.R = (short) 150;
        this.T = 18.0f;
        this.U = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setTypeface(pm.o());
        s98.n(textPaint2, pm.M(15.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence, boolean z) {
        int i;
        ValueAnimator valueAnimator;
        q33 q33Var;
        if (this.P != charSequence) {
            StaticLayout staticLayout = this.s;
            CharSequence text = staticLayout != null ? staticLayout.getText() : null;
            int i2 = this.y;
            this.P = charSequence;
            this.L = z;
            this.x = this.s;
            this.w = this.r;
            Typeface o = pm.o();
            TextPaint textPaint = this.H;
            textPaint.setTypeface(o);
            this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
            this.r = null;
            this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            setContentDescription(charSequence);
            invalidate();
            this.b0 = null;
            this.a0 = null;
            this.W = null;
            if (this.V && this.w == null && text != null) {
                int min = Math.min(text.length(), charSequence.length());
                i = 0;
                while (i < min && text.charAt(i) == charSequence.charAt(i)) {
                    i++;
                }
                if (i != text.length() && i != charSequence.length()) {
                    while (i > 0 && text.charAt(i - 1) != ' ') {
                        i--;
                    }
                    if (i > 0 && this.x != null) {
                        CharSequence subSequence = charSequence.subSequence(0, i);
                        CharSequence subSequence2 = text.subSequence(i, text.length());
                        CharSequence subSequence3 = charSequence.subSequence(i, charSequence.length());
                        this.c0 = Layout.getDesiredWidth(subSequence, textPaint);
                        this.d0 = i2;
                        int ceil = (int) Math.ceil(this.c0);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        this.W = new StaticLayout(subSequence, textPaint, ceil, alignment, 1.0f, 0.0f, true);
                        this.a0 = new StaticLayout(subSequence2, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence2, textPaint)), alignment, 1.0f, 0.0f, true);
                        this.b0 = new StaticLayout(subSequence3, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence3, textPaint)), alignment, 1.0f, 0.0f, true);
                    }
                    if (this.x == null || this.w != null) {
                        valueAnimator = this.J;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        this.K = 0.0f;
                        this.f0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.addUpdateListener(new w5b(this, (byte) 20));
                        this.J.setDuration(this.R);
                        q33Var = this.S;
                        if (q33Var != null) {
                            this.J.setInterpolator(q33Var);
                        }
                        this.J.start();
                    }
                    return;
                }
            }
            i = 0;
            if (i > 0) {
                CharSequence subSequence4 = charSequence.subSequence(0, i);
                CharSequence subSequence22 = text.subSequence(i, text.length());
                CharSequence subSequence32 = charSequence.subSequence(i, charSequence.length());
                this.c0 = Layout.getDesiredWidth(subSequence4, textPaint);
                this.d0 = i2;
                int ceil2 = (int) Math.ceil(this.c0);
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                this.W = new StaticLayout(subSequence4, textPaint, ceil2, alignment2, 1.0f, 0.0f, true);
                this.a0 = new StaticLayout(subSequence22, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence22, textPaint)), alignment2, 1.0f, 0.0f, true);
                this.b0 = new StaticLayout(subSequence32, textPaint, (int) Math.ceil(Layout.getDesiredWidth(subSequence32, textPaint)), alignment2, 1.0f, 0.0f, true);
            }
            if (this.x == null) {
            }
            valueAnimator = this.J;
            if (valueAnimator != null) {
            }
            this.K = 0.0f;
            this.f0 = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.J = ofFloat2;
            ofFloat2.addUpdateListener(new w5b(this, (byte) 20));
            this.J.setDuration(this.R);
            q33Var = this.S;
            if (q33Var != null) {
            }
            this.J.start();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        km9 km9Var = this.I;
        if (km9Var != null) {
            km9Var.setState(getDrawableState());
        }
    }

    public ave getResourceProvider() {
        return null;
    }

    public float getTopOffset() {
        return 0.0f;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        km9 km9Var = this.I;
        if (km9Var != null) {
            km9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        StaticLayout staticLayout = this.s;
        int u0 = eve.u0(isEnabled() ? this.Q : eve.s6, getResourceProvider());
        int i = this.M;
        TextPaint textPaint = this.H;
        if (i != u0) {
            this.M = u0;
            textPaint.setColor(u0);
        }
        int u02 = eve.u0(eve.De, getResourceProvider());
        int i2 = this.N;
        TextPaint textPaint2 = this.d;
        if (i2 != u02) {
            this.N = u02;
            textPaint2.setColor(u02);
        }
        int u03 = eve.u0(eve.eg, getResourceProvider());
        int i3 = this.O;
        Paint paint = this.e;
        if (i3 != u03) {
            this.O = u03;
            paint.setColor(u03);
        }
        if (getParent() != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
            if (this.n != eve.u0(this.Q, getResourceProvider()) || this.I == null) {
                int M = pm.M(60.0f);
                int u04 = eve.u0(this.Q, getResourceProvider());
                this.n = u04;
                km9 g0 = eve.g0(M, 0, im2.p(u04, 26));
                this.I = g0;
                g0.setCallback(this);
            }
            int M2 = getLeft() + measuredWidth2 <= 0 ? measuredWidth2 - pm.M(20.0f) : measuredWidth2;
            int i4 = measuredWidth2 + measuredWidth;
            if (i4 > ((View) getParent()).getMeasuredWidth()) {
                i4 += pm.M(20.0f);
            }
            int i5 = measuredWidth / 2;
            this.I.setBounds(M2, (getMeasuredHeight() / 2) - i5, i4, (getMeasuredHeight() / 2) + i5);
            this.I.draw(canvas);
        }
        if (this.s != null) {
            canvas.save();
            if (this.K != 1.0f) {
                if (this.W != null) {
                    int alpha = textPaint.getAlpha();
                    float V1 = pm.V1(this.d0, this.y, this.K);
                    float measuredWidth3 = ((getMeasuredWidth() - V1) / 2.0f) - (this.h / 2.0f);
                    f = 2.0f;
                    float topOffset = getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2.0f);
                    f2 = 6.0f;
                    float M3 = pm.M(this.T) * (this.L ? 1.0f : -1.0f);
                    canvas.save();
                    canvas.translate(measuredWidth3, topOffset);
                    this.W.draw(canvas);
                    canvas.clipRect(this.c0 - pm.M(1.0f), -pm.M(3.0f), V1 + pm.M(4.0f), pm.M(3.0f) + this.s.getHeight());
                    canvas.save();
                    canvas.translate(this.c0, (-M3) * this.K);
                    float f4 = alpha;
                    textPaint.setAlpha((int) ((1.0f - this.K) * f4));
                    this.a0.draw(canvas);
                    canvas.restore();
                    canvas.translate(this.c0, (1.0f - this.K) * M3);
                    textPaint.setAlpha((int) (f4 * this.K));
                    this.b0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                } else {
                    f = 2.0f;
                    f2 = 6.0f;
                    if (this.x != null) {
                        int alpha2 = textPaint.getAlpha();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.x.getWidth()) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        canvas.translate(this.w != null ? pm.M(3.0f) + (r8.getIntrinsicWidth() / 2) : 0, (this.L ? -1.0f : 1.0f) * pm.M(this.T) * this.K);
                        Drawable drawable = this.w;
                        if (drawable != null) {
                            f3 = 3.0f;
                            drawable.setBounds((-drawable.getIntrinsicWidth()) - pm.M(6.0f), pm.M(1.0f) + ((this.s.getHeight() - this.w.getIntrinsicHeight()) / 2), -pm.M(6.0f), pm.M(1.0f) + ((this.w.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            Drawable drawable2 = this.w;
                            float f5 = alpha2;
                            float f6 = this.e0;
                            drawable2.setAlpha((int) ((f6 >= 1.0f ? 1.0f - this.K : op1.v(this.f0, f6, 1.0f, 0.0f)) * f5));
                            this.w.draw(canvas);
                        } else {
                            f3 = 3.0f;
                        }
                        if (this.U != -1 && isEnabled()) {
                            textPaint.setColor(eve.u0(this.U, getResourceProvider()));
                        }
                        float f7 = alpha2;
                        float f8 = this.e0;
                        textPaint.setAlpha((int) ((f8 >= 1.0f ? 1.0f - this.K : op1.v(this.f0, f8, 1.0f, 0.0f)) * f7));
                        this.x.draw(canvas);
                        if (this.U != -1) {
                            textPaint.setColor(this.M);
                        }
                        canvas.restore();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.y) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        canvas.translate(this.r != null ? pm.M(f3) + (r8.getIntrinsicWidth() / 2) : 0, (1.0f - this.K) * (this.L ? 1.0f : -1.0f) * pm.M(this.T));
                        Drawable drawable3 = this.r;
                        if (drawable3 != null) {
                            drawable3.setBounds((-drawable3.getIntrinsicWidth()) - pm.M(6.0f), pm.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -pm.M(6.0f), pm.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            this.r.setAlpha((int) (this.K * f7));
                            this.r.draw(canvas);
                        }
                        textPaint.setAlpha((int) (f7 * this.K));
                        this.s.draw(canvas);
                        canvas.restore();
                        textPaint.setAlpha(alpha2);
                    }
                }
                canvas.restore();
            } else {
                f = 2.0f;
                f2 = 6.0f;
            }
            this.U = -1;
            int measuredWidth4 = ((getMeasuredWidth() - this.y) / 2) - (this.h / 2);
            canvas.translate(measuredWidth4 + (this.r != null ? pm.M(3.0f) + (r4.getIntrinsicWidth() / 2) : 0), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
            Drawable drawable4 = this.r;
            if (drawable4 != null) {
                drawable4.setBounds((-drawable4.getIntrinsicWidth()) - pm.M(f2), pm.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -pm.M(f2), pm.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                this.r.setAlpha(jq7.d4);
                this.r.draw(canvas);
            }
            this.s.draw(canvas);
            canvas.restore();
        } else {
            f = 2.0f;
            f2 = 6.0f;
        }
        if (this.b == null || staticLayout == null) {
            return;
        }
        int ceil = (int) Math.ceil(staticLayout.getLineWidth(0));
        int M4 = pm.M(f2) + ((((getMeasuredWidth() - ceil) / 2) + ceil) - (this.h / 2));
        float f9 = M4;
        float measuredHeight = (getMeasuredHeight() / 2) - pm.M(10.0f);
        float f10 = M4 + this.h;
        float M5 = pm.M(10.0f) + (getMeasuredHeight() / 2);
        RectF rectF = this.f;
        rectF.set(f9, measuredHeight, f10, M5);
        canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
        canvas.drawText(this.b, rectF.centerX() - (this.c / f), rectF.top + pm.M(14.5f), textPaint2);
    }

    public void setCounter(int i) {
        if (this.a != i) {
            this.a = i;
            if (i == 0) {
                this.b = null;
                this.h = 0;
            } else {
                this.b = pm.p0(i, 0);
                this.c = (int) Math.ceil(this.d.measureText(r3));
                int max = Math.max(pm.M(20.0f), pm.M(12.0f) + this.c);
                if (this.h != max) {
                    this.h = max;
                }
            }
            invalidate();
        }
    }

    public void setReplaceOutEnd(float f) {
        this.e0 = f;
    }

    public void setRollChangedWords(boolean z) {
        this.V = z;
    }

    public void setText(CharSequence charSequence) {
        Typeface o = pm.o();
        TextPaint textPaint = this.H;
        textPaint.setTypeface(o);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    public void setTextColorKey(int i) {
        ValueAnimator valueAnimator;
        if (this.Q != i && (valueAnimator = this.J) != null && valueAnimator.isRunning() && this.x != null) {
            this.U = this.Q;
        }
        this.Q = i;
        invalidate();
    }

    public void setTextInfo(CharSequence charSequence) {
        TextPaint textPaint = this.H;
        textPaint.setTypeface(null);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y + 1, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        km9 km9Var = this.I;
        return km9Var != null ? km9Var == drawable || super.verifyDrawable(drawable) : super.verifyDrawable(drawable);
    }
}
