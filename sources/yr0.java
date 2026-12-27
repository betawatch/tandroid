// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yr0 extends View implements hrd {
    public final e4a H;
    public boolean I;
    public int J;
    public qj9 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final vr0 d;
    public final qj9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public yr0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        vr0 vr0Var = new vr0(this);
        this.d = vr0Var;
        qj9 qj9Var = new qj9(R.raw.bot_webview_sheet_to_cross, an.M(20.0f), an.M(20.0f));
        this.e = qj9Var;
        this.n = qo6.M0(2131752834, null);
        this.I = true;
        updateColors();
        vr0Var.n = true;
        vr0Var.h = false;
        vr0Var.a(false, 0.0f);
        vr0Var.setCallback(this);
        textPaint.setTypeface(an.o());
        vr0Var.a.setStrokeCap(Paint.Cap.ROUND);
        vr0Var.l = true;
        int M = an.M(16.0f);
        int v0 = ord.v0(null, ord.zi, false);
        this.J = v0;
        e4a h0 = ord.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        qj9Var.setCallback(this);
        qj9Var.N(this);
        setContentDescription(qo6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Of));
        hashSet.add(Integer.valueOf(ord.Qf));
        hashSet.add(Integer.valueOf(ord.zi));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.r != null) {
            boolean z2 = this.f;
            float f = this.h;
            if (z2) {
                if (f != 1.0f) {
                    float f2 = f + 0.10666667f;
                    this.h = f2;
                    if (f2 > 1.0f) {
                        this.h = 1.0f;
                    } else {
                        invalidate();
                    }
                    z = true;
                }
                z = false;
            } else {
                if (f != 0.0f) {
                    float f3 = f - 0.10666667f;
                    this.h = f3;
                    if (f3 < 0.0f) {
                        this.h = 0.0f;
                    } else {
                        invalidate();
                    }
                    z = true;
                }
                z = false;
            }
            float interpolation = d93.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, ayb.f(this.s, an.M(4.0f), interpolation, an.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, an.M(16.0f), an.M(16.0f), this.b);
                int v0 = ord.v0(null, ord.zi, false);
                if (v0 != this.J) {
                    e4a e4aVar = this.H;
                    this.J = v0;
                    ord.G1(e4aVar, v0, true);
                }
                e4a e4aVar2 = this.H;
                RectF rectF = this.a;
                e4aVar2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(an.M(9.5f), an.M(6.0f));
                qj9 qj9Var = this.e;
                qj9Var.setBounds(0, 0, qj9Var.b, qj9Var.c);
                qj9Var.draw(canvas);
                canvas.restore();
                if (qj9Var.m0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(an.M(8.0f), an.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(an.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
                this.r.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.H.setState(getDrawableState());
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.H.jumpToCurrentState();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.M != size || this.r == null) {
            this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            float M = an.M(15.0f);
            TextPaint textPaint = this.c;
            textPaint.setTextSize(M);
            this.M = size;
            int i3 = (int) (an.q.x * 0.6f);
            StaticLayout c = xjb.c(p24.m(this.n, textPaint.getFontMetricsInt(), false, null, 0), textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            this.s = c.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        int M2 = an.M(40.0f);
        if (this.f) {
            M2 = de9.v(4.0f, (int) this.s, M2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
    }

    public void setDrawBackgroundDrawable(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setOpened(boolean z) {
        if (this.w != z) {
            this.w = z;
        }
        if (!this.x) {
            this.d.a(true, z ? 1.0f : 0.0f);
            return;
        }
        if (this.y != z) {
            qj9 qj9Var = this.e;
            qj9Var.stop();
            qj9Var.h = true;
            qj9Var.L(z ? qj9Var.e[0] : 1);
            qj9Var.start();
            this.y = z;
        }
    }

    public void setWebView(boolean z) {
        this.x = z;
        invalidate();
    }

    @Override // hrd
    public final void updateColors() {
        TextPaint textPaint = this.c;
        try {
            this.b.setColor(ord.v0(null, ord.Of, false));
            int v0 = ord.v0(null, ord.Qf, false);
            vr0 vr0Var = this.d;
            vr0Var.k = v0;
            vr0Var.j = v0;
            qj9 qj9Var = this.e;
            if (qj9Var != null && (qj9Var != this.K || v0 != this.L)) {
                this.K = qj9Var;
                this.L = v0;
                qj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.H == drawable;
    }
}
