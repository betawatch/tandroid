// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z29 {
    public final su3 a;
    public final int b;
    public final int c;
    public final int d;
    public final d39 e;
    public final TextPaint f;
    public RectF g;

    public z29(su3 su3Var, Layout layout, Spanned spanned, d39 d39Var) {
        int i;
        int i2;
        this.a = su3Var;
        this.e = d39Var;
        this.f = layout.getPaint();
        d39Var.c = spanned.getSpanStart(d39Var);
        boolean z = d39Var.a;
        int spanEnd = spanned.getSpanEnd(d39Var);
        d39Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(d39Var.d) != '\n' && spanned.charAt(d39Var.d - 1) == '\n') {
            d39Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(d39Var.c);
        int lineForOffset2 = layout.getLineForOffset(d39Var.d);
        d39Var.f = lineForOffset2 - lineForOffset < 1;
        d39Var.h = lineForOffset <= 0;
        d39Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (d39Var.f) {
                i = 0;
            } else {
                i = (d39Var.h ? 2 : 0) + 3;
            }
            this.b = pm.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (d39Var.f) {
                i2 = 0;
            } else {
                i2 = (d39Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - pm.M(2 - i2);
        } else {
            this.b = pm.M(3 - (d39Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - pm.M(2 - (d39Var.f ? 1 : 2));
        }
        d39Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                d39Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && su3Var != null && d39Var.N == null) {
            d39Var.N = new uc4(su3Var);
        }
    }

    public final void a(Canvas canvas, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        int i3;
        float f;
        Path path4;
        Path path5;
        Path path6;
        d39 d39Var = this.e;
        int i4 = d39Var.M;
        float[] fArr = d39Var.H;
        boolean z = d39Var.a;
        Paint paint = d39Var.y;
        Paint paint2 = d39Var.J;
        float[] fArr2 = d39Var.K;
        Drawable drawable = d39Var.x;
        if (i4 != i2) {
            d39Var.M = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(im2.p(i2, 30));
        }
        int M = z ? i : pm.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = pm.P;
        int i6 = this.b;
        float f2 = i6;
        float f3 = i5;
        int i7 = i5;
        int i8 = this.c;
        float f4 = i8;
        rectF.set(0.0f, f2, f3, f4);
        fArr[7] = 0.0f;
        fArr[6] = 0.0f;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        float M2 = pm.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = d39Var.I;
        path.rewind();
        path2 = d39Var.I;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = d39Var.I;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || d39Var.N == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = pm.M(3.333f);
            i3 = i8;
            f = f2;
            d39Var.N.c(canvas, this.g, i7 - M3, i8 - M3, i2, d39Var.e, b());
        }
        rectF.set(-pm.M(3.0f), f, 0.0f, f4);
        float M4 = pm.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = d39Var.L;
        path4.rewind();
        path5 = d39Var.L;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = d39Var.L;
        canvas.drawPath(path6, paint2);
        if (!d39Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > pm.M(8.0f) + i6) {
                intrinsicHeight = pm.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - pm.M(4.0f), intrinsicHeight, i7 - pm.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(jq7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
