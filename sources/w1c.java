// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w1c extends ReplacementSpan {
    public float a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Paint d;

    public w1c(int i, Paint paint, String str) {
        this.b = str;
        this.c = i;
        this.d = paint;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2 = (i3 + i5) / 2.0f;
        float M = cm.M(19.0f);
        paint.setColor(this.c);
        float f3 = M / 2.0f;
        canvas.drawRoundRect(f, f2 - f3, f + this.a + cm.M(11.33f), f2 + f3, f3, f3, this.d);
        canvas.drawText(this.b, cm.O(5.66f) + f, i5 - cm.M(6.0f), paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float O = cm.O(11.33f);
        float measureText = paint.measureText(this.b);
        this.a = measureText;
        return (int) (O + measureText);
    }
}
