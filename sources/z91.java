// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z91 extends TextView {
    public final Paint a;
    public final /* synthetic */ rtb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(Context context, rtb rtbVar) {
        super(context);
        this.b = rtbVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = wtb.p1(0.8f, wtb.v0(wtb.z6, this.b));
        Paint paint = this.a;
        paint.setColor(p1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - ol.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + ol.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
