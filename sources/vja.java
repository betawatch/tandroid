// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vja extends View implements s84 {
    public final wn0 H;
    public int I;
    public int J;
    public int K;
    public final sja a;
    public final int b;
    public final uja c;
    public final tja d;
    public final Drawable e;
    public final qh2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final wn0 x;
    public final wn0 y;

    public vja(Context context, sja sjaVar, int i, String str, uja ujaVar, tja tjaVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        q33 q33Var = q33.h;
        this.x = new wn0(0, this, q33Var, 380L, true);
        this.y = new wn0(1, this, q33Var, 250L, false);
        this.H = new wn0(2, this, q33Var, 380L, true);
        this.a = sjaVar;
        this.b = i;
        this.c = ujaVar;
        this.d = tjaVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        qh2 qh2Var = new qh2(pm.M(18.0f), pm.M(2.0f), -1);
        this.f = qh2Var;
        qh2Var.setCallback(this);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new baa(this, (byte) 6));
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0 || i == 2) {
            this.a.t();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        t84 t84Var;
        wn0 wn0Var = this.x;
        if (wn0Var.f == z && (z2 || (t84Var = wn0Var.h) == null || !t84Var.h)) {
            return;
        }
        sja sjaVar = this.a;
        wn0Var.a(z, z2 && sjaVar.O());
        K(0, wn0Var.e, 0.0f, null);
        sjaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.O());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        t84 t84Var;
        wn0 wn0Var = this.H;
        if (wn0Var.f == z && (z2 || (t84Var = wn0Var.h) == null || !t84Var.h)) {
            return;
        }
        sja sjaVar = this.a;
        wn0Var.a(z, z2 && sjaVar.O());
        K(2, wn0Var.e, 0.0f, null);
        sjaVar.requestLayout();
    }

    public final void d() {
        sja sjaVar = this.a;
        ave aveVar = sjaVar.a;
        this.I = eve.u0(eve.xi, aveVar);
        this.J = im2.f(0.5f, eve.u0(eve.U6, aveVar), this.I);
        int u0 = eve.u0(eve.Bi, aveVar);
        this.K = u0;
        int i = sjaVar.u0;
        uja ujaVar = this.c;
        uja ujaVar2 = uja.b;
        if (ujaVar != ujaVar2) {
            u0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        setBackground(eve.W(ujaVar == ujaVar2 ? eve.q1(0.2f, this.K) : sjaVar.w0, pm.M(23.0f), pm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == tja.a || TextUtils.isEmpty(this.s)) {
            return pm.M(46.0f);
        }
        return tm6.g(32.0f, (int) Math.ceil(this.w), pm.M(46.0f));
    }

    public tja getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public uja getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            return (this.c == uja.b || this.x.f) ? 1.0f : 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        return this.H.e * (this.c == uja.b ? 1.0f : this.x.e);
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.H.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == uja.b) {
            int f2 = im2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = pm.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == tja.a || TextUtils.isEmpty(this.s)) {
                f = 0.0f;
                Drawable drawable = this.e;
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                drawable.setBounds((int) ((width - intrinsicWidth) / 2.0f), (int) ((height - intrinsicHeight) / 2.0f), (int) ((intrinsicWidth + width) / 2.0f), (int) ((intrinsicHeight + height) / 2.0f));
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } else {
                TextPaint textPaint = this.h;
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) (alpha * f5));
                float descent = ((height - textPaint.descent()) - textPaint.ascent()) / 2.0f;
                CharSequence charSequence = this.s;
                f = 0.0f;
                canvas.drawText(charSequence, 0, charSequence.length(), (width - this.w) / 2.0f, descent, textPaint);
                textPaint.setAlpha(alpha);
            }
            canvas.restore();
        } else {
            f = 0.0f;
        }
        if (f4 > f) {
            float V12 = pm.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            qh2 qh2Var = this.f;
            qh2Var.setBounds(0, 0, (int) width, (int) height);
            qh2Var.setAlpha((int) (f4 * 255.0f));
            qh2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), pm.M(46.0f));
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (TextUtils.equals(this.s, charSequence)) {
            return;
        }
        this.s = charSequence;
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.s;
        if (charSequence2 != null) {
            f = this.h.measureText(charSequence2, 0, charSequence2.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        requestLayout();
        this.a.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        this.a.invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f || super.verifyDrawable(drawable);
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
