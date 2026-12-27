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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yr0 extends View implements ypd {
    public final f3a H;
    public boolean I;
    public int J;
    public qi9 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final vr0 d;
    public final qi9 e;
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
        qi9 qi9Var = new qi9(R.raw.bot_webview_sheet_to_cross, an.M(20.0f), an.M(20.0f));
        this.e = qi9Var;
        this.n = oo6.M0(2131752834, null);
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
        int v0 = fqd.v0(null, fqd.zi, false);
        this.J = v0;
        f3a h0 = fqd.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        qi9Var.setCallback(this);
        qi9Var.N(this);
        setContentDescription(oo6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Of));
        hashSet.add(Integer.valueOf(fqd.Qf));
        hashSet.add(Integer.valueOf(fqd.zi));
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
            float interpolation = c93.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, uwb.f(this.s, an.M(4.0f), interpolation, an.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, an.M(16.0f), an.M(16.0f), this.b);
                int v0 = fqd.v0(null, fqd.zi, false);
                if (v0 != this.J) {
                    f3a f3aVar = this.H;
                    this.J = v0;
                    fqd.G1(f3aVar, v0, true);
                }
                f3a f3aVar2 = this.H;
                RectF rectF = this.a;
                f3aVar2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(an.M(9.5f), an.M(6.0f));
                qi9 qi9Var = this.e;
                qi9Var.setBounds(0, 0, qi9Var.b, qi9Var.c);
                qi9Var.draw(canvas);
                canvas.restore();
                if (qi9Var.m0) {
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
            StaticLayout c = yib.c(o24.m(this.n, textPaint.getFontMetricsInt(), false, null, 0), textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            this.s = c.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        int M2 = an.M(40.0f);
        if (this.f) {
            M2 = dd9.v(4.0f, (int) this.s, M2);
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
            qi9 qi9Var = this.e;
            qi9Var.stop();
            qi9Var.h = true;
            qi9Var.L(z ? qi9Var.e[0] : 1);
            qi9Var.start();
            this.y = z;
        }
    }

    public void setWebView(boolean z) {
        this.x = z;
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        TextPaint textPaint = this.c;
        try {
            this.b.setColor(fqd.v0(null, fqd.Of, false));
            int v0 = fqd.v0(null, fqd.Qf, false);
            vr0 vr0Var = this.d;
            vr0Var.k = v0;
            vr0Var.j = v0;
            qi9 qi9Var = this.e;
            if (qi9Var != null && (qi9Var != this.K || v0 != this.L)) {
                this.K = qi9Var;
                this.L = v0;
                qi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.H == drawable;
    }
}
