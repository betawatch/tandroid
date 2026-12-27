// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vxa extends View implements hrd {
    public Random a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public float f;
    public float h;
    public float n;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Paint paint = this.c;
        Paint paint2 = this.b;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e38.d4, 31);
        float f2 = 3.0f;
        int measuredWidth = (getMeasuredWidth() / 2) - an.M(3.0f);
        int M = an.M(1.0f) + ((an.M(1.0f) + measuredWidth) * 7);
        d93 d93Var = d93.g;
        float f3 = this.f;
        float interpolation = d93Var.getInterpolation(f3 > 0.4f ? (f3 - 0.4f) / 0.6f : 0.0f);
        float f4 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-de9.f(4.0f, getMeasuredHeight(), M)) * f4);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int M2 = ((an.M(1.0f) + measuredWidth) * i) + an.M(f2);
            RectF rectF = an.P;
            float f5 = M2;
            float f6 = M2 + measuredWidth;
            rectF.set(0.0f, f5, measuredWidth, f6);
            canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), paint2);
            rectF.set(an.M(1.0f) + measuredWidth, f5, de9.v(1.0f, measuredWidth, measuredWidth), f6);
            canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), paint2);
            i++;
            f2 = f2;
        }
        float f7 = f2;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), an.M(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - an.M(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), an.M(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - an.M(21.0f)) * f4) + an.M(f7);
        RectF rectF2 = an.P;
        rectF2.set(getMeasuredWidth() - an.M(f7), measuredHeight, getMeasuredWidth(), an.M(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, an.M(1.5f), an.M(1.5f), paint);
        float centerY = rectF2.centerY();
        float M3 = an.M(0.5f) + measuredWidth;
        rectF2.set(M3 - an.M(8.0f), centerY - an.M(f7), M3 + an.M(8.0f), centerY + an.M(f7));
        canvas.drawRoundRect(rectF2, an.M(f7), an.M(f7), paint);
        float f8 = this.f + 0.016f;
        this.f = f8;
        if (f8 > 1.0f) {
            this.h = this.n;
            float abs = Math.abs(this.a.nextInt() % 1001) / 1000.0f;
            this.n = abs;
            if (abs > this.h) {
                f = abs + 0.3f;
                this.n = f;
            } else {
                f = abs - 0.3f;
                this.n = f;
            }
            this.n = Math.max(0.0f, Math.min(1.0f, f));
            this.f = 0.0f;
        }
        invalidate();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            Paint paint = this.b;
            int i = ord.ag;
            paint.setColor(gr2.p(ord.v0(null, i, false), 76));
            this.c.setColor(ord.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
