// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x3c extends ReplacementSpan {
    public float a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Paint d;

    public x3c(int i, Paint paint, String str) {
        this.b = str;
        this.c = i;
        this.d = paint;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2 = (i3 + i5) / 2.0f;
        float M = cn.M(19.0f);
        paint.setColor(this.c);
        float f3 = M / 2.0f;
        canvas.drawRoundRect(f, f2 - f3, f + this.a + cn.M(11.33f), f2 + f3, f3, f3, this.d);
        canvas.drawText(this.b, cn.O(5.66f) + f, i5 - cn.M(6.0f), paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float O = cn.O(11.33f);
        float measureText = paint.measureText(this.b);
        this.a = measureText;
        return (int) (O + measureText);
    }
}
