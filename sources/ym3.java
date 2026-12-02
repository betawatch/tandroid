// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ym3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = xtb.w0(null, xtb.d6, false);
        Paint paint = this.b;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = ol.P;
        rectF.set(ol.M(12.0f), ol.M(6.0f), getMeasuredWidth() - ol.M(12.0f), getMeasuredHeight() - ol.M(12.0f));
        this.a.addRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), Path.Direction.CW);
    }
}
