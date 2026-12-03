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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w69 {
    public final dw3 a;
    public final int b;
    public final int c;
    public final int d;
    public final a79 e;
    public final TextPaint f;
    public RectF g;

    public w69(dw3 dw3Var, Layout layout, Spanned spanned, a79 a79Var) {
        int i;
        int i2;
        this.a = dw3Var;
        this.e = a79Var;
        this.f = layout.getPaint();
        a79Var.c = spanned.getSpanStart(a79Var);
        boolean z = a79Var.a;
        int spanEnd = spanned.getSpanEnd(a79Var);
        a79Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(a79Var.d) != '\n' && spanned.charAt(a79Var.d - 1) == '\n') {
            a79Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(a79Var.c);
        int lineForOffset2 = layout.getLineForOffset(a79Var.d);
        a79Var.f = lineForOffset2 - lineForOffset < 1;
        a79Var.h = lineForOffset <= 0;
        a79Var.n = lineForOffset2 + 1 >= layout.getLineCount();
        if (z) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (a79Var.f) {
                i = 0;
            } else {
                i = (a79Var.h ? 2 : 0) + 3;
            }
            this.b = ol.M(3 - i) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (a79Var.f) {
                i2 = 0;
            } else {
                i2 = (a79Var.n ? 2 : 0) + 3;
            }
            this.c = lineBottom - ol.M(2 - i2);
        } else {
            this.b = ol.M(3 - (a79Var.f ? 1 : 2)) + layout.getLineTop(lineForOffset);
            this.c = layout.getLineBottom(lineForOffset2) - ol.M(2 - (a79Var.f ? 1 : 2));
        }
        a79Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                a79Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z && dw3Var != null && a79Var.K == null) {
            a79Var.K = new re4(dw3Var);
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
        a79 a79Var = this.e;
        int i4 = a79Var.J;
        float[] fArr = a79Var.E;
        boolean z = a79Var.a;
        Paint paint = a79Var.y;
        Paint paint2 = a79Var.G;
        float[] fArr2 = a79Var.H;
        Drawable drawable = a79Var.x;
        if (i4 != i2) {
            a79Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(lo2.o(i2, 30));
        }
        int M = z ? i : ol.M(32.0f) + this.d;
        int i5 = ((double) M) >= ((double) i) * 0.95d ? i : M;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = ol.P;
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
        float M2 = ol.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = a79Var.F;
        path.rewind();
        path2 = a79Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = a79Var.F;
        canvas.drawPath(path3, paint);
        if (!z || this.a == null || a79Var.K == null) {
            i3 = i8;
            f = f2;
        } else {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = ol.M(3.333f);
            i3 = i8;
            f = f2;
            a79Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, a79Var.e, b());
        }
        rectF.set(-ol.M(3.0f), f, 0.0f, f4);
        float M4 = ol.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = a79Var.I;
        path4.rewind();
        path5 = a79Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = a79Var.I;
        canvas.drawPath(path6, paint2);
        if (!a79Var.r) {
            int intrinsicHeight = (int) (((i6 + i3) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > ol.M(8.0f) + i6) {
                intrinsicHeight = ol.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - ol.M(4.0f), intrinsicHeight, i7 - ol.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(ds7.d4);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        return this.e.a && ((float) (this.c - this.b)) > (this.f.getTextSize() * 1.3f) * 3.0f;
    }
}
