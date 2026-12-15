// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vc8 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public vc8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(eyb.p1(0.3f, eyb.v0(null, eyb.Yd, false)));
    }

    public final void a(int i) {
        sc8 sc8Var = (sc8) this.c;
        if (sc8Var != null) {
            sc8Var.a = i / 2.0f;
            sc8Var.d();
            this.b = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                sc8 sc8Var = (sc8) obj;
                if (sc8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    sc8Var.setBounds((int) (bm.M(3.0f) + f), i6 - this.b, (int) (f + bm.M(5.0f) + i7), i6 + i7);
                    sc8Var.draw(canvas);
                    break;
                }
                break;
            default:
                float M = ((i3 + i5) / 2.0f) + bm.M(1.33f);
                float M2 = bm.M(6.66f);
                RectF rectF = bm.P;
                float f2 = M2 / 2.0f;
                rectF.set(f, M - f2, this.b + f, M + f2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(eyb.p1(0.3f, eyb.v0(null, eyb.Yd, false)));
                canvas.drawRoundRect(rectF, f2, f2, paint2);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return bm.M(3.0f) + bm.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public vc8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = bm.M(21.0f);
        this.c = z ? sc8.c(i, i2) : sc8.a(i, i2);
    }
}
