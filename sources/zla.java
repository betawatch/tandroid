// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zla extends View implements evb {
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
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rt7.d4, 31);
        float f2 = 3.0f;
        int measuredWidth = (getMeasuredWidth() / 2) - pl.M(3.0f);
        int M = pl.M(1.0f) + ((pl.M(1.0f) + measuredWidth) * 7);
        j63 j63Var = j63.g;
        float f3 = this.f;
        float interpolation = j63Var.getInterpolation(f3 > 0.4f ? (f3 - 0.4f) / 0.6f : 0.0f);
        float f4 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-io9.f(4.0f, getMeasuredHeight(), M)) * f4);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int M2 = ((pl.M(1.0f) + measuredWidth) * i) + pl.M(f2);
            RectF rectF = pl.P;
            float f5 = M2;
            float f6 = M2 + measuredWidth;
            rectF.set(0.0f, f5, measuredWidth, f6);
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), paint2);
            rectF.set(pl.M(1.0f) + measuredWidth, f5, io9.v(1.0f, measuredWidth, measuredWidth), f6);
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), paint2);
            i++;
            f2 = f2;
        }
        float f7 = f2;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), pl.M(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - pl.M(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), pl.M(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - pl.M(21.0f)) * f4) + pl.M(f7);
        RectF rectF2 = pl.P;
        rectF2.set(getMeasuredWidth() - pl.M(f7), measuredHeight, getMeasuredWidth(), pl.M(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, pl.M(1.5f), pl.M(1.5f), paint);
        float centerY = rectF2.centerY();
        float M3 = pl.M(0.5f) + measuredWidth;
        rectF2.set(M3 - pl.M(8.0f), centerY - pl.M(f7), M3 + pl.M(8.0f), centerY + pl.M(f7));
        canvas.drawRoundRect(rectF2, pl.M(f7), pl.M(f7), paint);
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

    @Override // evb
    public final void updateColors() {
        try {
            Paint paint = this.b;
            int i = lvb.gg;
            paint.setColor(mo2.o(lvb.w0(null, i, false), 76));
            this.c.setColor(lvb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
