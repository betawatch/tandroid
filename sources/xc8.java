// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xc8 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public xc8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(gyb.p1(0.3f, gyb.v0(null, gyb.Yd, false)));
    }

    public final void a(int i) {
        uc8 uc8Var = (uc8) this.c;
        if (uc8Var != null) {
            uc8Var.a = i / 2.0f;
            uc8Var.d();
            this.b = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                uc8 uc8Var = (uc8) obj;
                if (uc8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    uc8Var.setBounds((int) (bm.M(3.0f) + f), i6 - this.b, (int) (f + bm.M(5.0f) + i7), i6 + i7);
                    uc8Var.draw(canvas);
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
                paint2.setColor(gyb.p1(0.3f, gyb.v0(null, gyb.Yd, false)));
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

    public xc8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = bm.M(21.0f);
        this.c = z ? uc8.c(i, i2) : uc8.a(i, i2);
    }
}
