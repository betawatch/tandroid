// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z68 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public z68(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(eve.q1(0.3f, eve.v0(null, eve.Yd, false)));
    }

    public final void a(int i) {
        w68 w68Var = (w68) this.c;
        if (w68Var != null) {
            w68Var.a = i / 2.0f;
            w68Var.d();
            this.b = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                w68 w68Var = (w68) obj;
                if (w68Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    w68Var.setBounds((int) (pm.M(3.0f) + f), i6 - this.b, (int) (f + pm.M(5.0f) + i7), i6 + i7);
                    w68Var.draw(canvas);
                    break;
                }
                break;
            default:
                float M = ((i3 + i5) / 2.0f) + pm.M(1.33f);
                float M2 = pm.M(6.66f);
                RectF rectF = pm.P;
                float f2 = M2 / 2.0f;
                rectF.set(f, M - f2, this.b + f, M + f2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(eve.q1(0.3f, eve.v0(null, eve.Yd, false)));
                canvas.drawRoundRect(rectF, f2, f2, paint2);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return pm.M(3.0f) + pm.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public z68(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = pm.M(21.0f);
        this.c = z ? w68.c(i, i2) : w68.a(i, i2);
    }
}
