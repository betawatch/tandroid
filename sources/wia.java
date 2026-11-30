// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wia extends View implements qrb {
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
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lq7.d4, 31);
        float f2 = 3.0f;
        int measuredWidth = (getMeasuredWidth() / 2) - hl.M(3.0f);
        int M = hl.M(1.0f) + ((hl.M(1.0f) + measuredWidth) * 7);
        v43 v43Var = v43.g;
        float f3 = this.f;
        float interpolation = v43Var.getInterpolation(f3 > 0.4f ? (f3 - 0.4f) / 0.6f : 0.0f);
        float f4 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-jl9.f(4.0f, getMeasuredHeight(), M)) * f4);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int M2 = ((hl.M(1.0f) + measuredWidth) * i) + hl.M(f2);
            RectF rectF = hl.P;
            float f5 = M2;
            float f6 = M2 + measuredWidth;
            rectF.set(0.0f, f5, measuredWidth, f6);
            canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), paint2);
            rectF.set(hl.M(1.0f) + measuredWidth, f5, jl9.v(1.0f, measuredWidth, measuredWidth), f6);
            canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), paint2);
            i++;
            f2 = f2;
        }
        float f7 = f2;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), hl.M(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - hl.M(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), hl.M(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - hl.M(21.0f)) * f4) + hl.M(f7);
        RectF rectF2 = hl.P;
        rectF2.set(getMeasuredWidth() - hl.M(f7), measuredHeight, getMeasuredWidth(), hl.M(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, hl.M(1.5f), hl.M(1.5f), paint);
        float centerY = rectF2.centerY();
        float M3 = hl.M(0.5f) + measuredWidth;
        rectF2.set(M3 - hl.M(8.0f), centerY - hl.M(f7), M3 + hl.M(8.0f), centerY + hl.M(f7));
        canvas.drawRoundRect(rectF2, hl.M(f7), hl.M(f7), paint);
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

    @Override // qrb
    public final void updateColors() {
        try {
            Paint paint = this.b;
            int i = xrb.gg;
            paint.setColor(fn2.o(xrb.w0(null, i, false), 76));
            this.c.setColor(xrb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
