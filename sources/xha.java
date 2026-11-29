// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xha extends View implements tqb {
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
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), op7.d4, 31);
        float f2 = 3.0f;
        int measuredWidth = (getMeasuredWidth() / 2) - hm.L(3.0f);
        int L = hm.L(1.0f) + ((hm.L(1.0f) + measuredWidth) * 7);
        r53 r53Var = r53.g;
        float f3 = this.f;
        float interpolation = r53Var.getInterpolation(f3 > 0.4f ? (f3 - 0.4f) / 0.6f : 0.0f);
        float f4 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-mk9.f(4.0f, getMeasuredHeight(), L)) * f4);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int L2 = ((hm.L(1.0f) + measuredWidth) * i) + hm.L(f2);
            RectF rectF = hm.P;
            float f5 = L2;
            float f6 = L2 + measuredWidth;
            rectF.set(0.0f, f5, measuredWidth, f6);
            canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), paint2);
            rectF.set(hm.L(1.0f) + measuredWidth, f5, mk9.w(1.0f, measuredWidth, measuredWidth), f6);
            canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), paint2);
            i++;
            f2 = f2;
        }
        float f7 = f2;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), hm.L(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - hm.L(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), hm.L(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - hm.L(21.0f)) * f4) + hm.L(f7);
        RectF rectF2 = hm.P;
        rectF2.set(getMeasuredWidth() - hm.L(f7), measuredHeight, getMeasuredWidth(), hm.L(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, hm.L(1.5f), hm.L(1.5f), paint);
        float centerY = rectF2.centerY();
        float L3 = hm.L(0.5f) + measuredWidth;
        rectF2.set(L3 - hm.L(8.0f), centerY - hm.L(f7), L3 + hm.L(8.0f), centerY + hm.L(f7));
        canvas.drawRoundRect(rectF2, hm.L(f7), hm.L(f7), paint);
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

    @Override // tqb
    public final void updateColors() {
        try {
            Paint paint = this.b;
            int i = brb.gg;
            paint.setColor(co2.p(brb.w0(null, i, false), 76));
            this.c.setColor(brb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
