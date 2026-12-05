// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w5b extends ReplacementSpan {
    public final Paint a;
    public final asb b;
    public final /* synthetic */ int c;

    public w5b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(lvb.p1(0.1f, i));
        this.b = new asb(str, 13.0f, pl.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = pl.P;
        rectF.set(f, (r12 - pl.M(20.0f)) / 2.0f, pl.M(12.0f) + f + this.b.c, (pl.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + pl.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (pl.M(12.0f) + this.b.c);
    }
}
