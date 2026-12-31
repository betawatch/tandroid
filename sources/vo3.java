// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vo3 extends ReplacementSpan {
    public final Paint a;
    private final Path b;
    public final float c;

    public vo3() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = 3.25f;
        vp1.r(paint, Paint.Style.STROKE, 1.25f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float M = f + pm.M(3.0f);
        float textSize = i4 - (paint.getTextSize() * 0.36f);
        int color = paint.getColor();
        Paint paint2 = this.a;
        paint2.setColor(color);
        this.b.rewind();
        Path path = this.b;
        float f2 = this.c;
        path.moveTo(M, textSize - pm.M(f2));
        this.b.lineTo(pm.M(f2) + M, textSize);
        this.b.lineTo(M, textSize + pm.M(f2));
        canvas.drawPath(this.b, paint2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return pm.M(this.c + 3.0f + 1.0f);
    }
}
