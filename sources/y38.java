// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y38 extends View implements ypd {
    public final Paint a;
    public final Paint b;
    public final go c;
    public final hp d;
    public int e;
    public float f;
    public ValueAnimator h;

    public y38(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        c93 c93Var = c93.h;
        this.c = new go(this, 0L, 320L, c93Var);
        hp hpVar = new hp(false, true, true);
        this.d = hpVar;
        this.f = 1.0f;
        paint.setColor(fqd.v0(null, fqd.xi, false));
        paint2.setColor(fqd.v0(null, fqd.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(4.0f));
        hpVar.setCallback(this);
        hpVar.n(0.35f, 200L, c93Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = hpVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(an.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        hpVar.w(an.M(13.3f));
        hpVar.u(fqd.v0(null, fqd.Bi, false));
        hpVar.N = an.M(64.0f);
        hpVar.b = 1;
    }

    public final boolean a(int i) {
        int i2 = this.e;
        if (i2 != i) {
            r1 = i2 < i;
            this.e = i;
            this.d.t(i > 0 ? String.valueOf(i) : "", true, true);
            if (r1) {
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.h = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.h = ofFloat;
                ofFloat.addUpdateListener(new jg6(this, (byte) 10));
                this.h.addListener(new io4(this, (byte) 29));
                w50.p(2.0f, this.h);
                this.h.setDuration(200L);
                this.h.start();
            }
        }
        return r1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.c.f(false, this.e > 0 ? 1.0f : 0.0f);
        canvas.save();
        float f2 = this.f;
        canvas.scale(f2 * f, f2 * f, getWidth() / 2.0f, getHeight() / 2.0f);
        hp hpVar = this.d;
        float O = an.O(12.66f) + hpVar.c();
        float O2 = an.O(20.3f);
        RectF rectF = an.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (f * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, an.M(30.0f), an.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, an.M(30.0f), an.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -an.M(1.0f));
        hpVar.setBounds(0, 0, getWidth(), getHeight());
        hpVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.a.setColor(fqd.v0(null, fqd.xi, false));
            this.b.setColor(fqd.v0(null, fqd.b5, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
