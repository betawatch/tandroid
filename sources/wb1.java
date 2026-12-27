// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wb1 extends TextView {
    public final Paint a;
    public final /* synthetic */ bqd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(Context context, bqd bqdVar) {
        super(context);
        this.b = bqdVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = fqd.q1(0.8f, fqd.u0(fqd.t6, this.b));
        Paint paint = this.a;
        paint.setColor(q1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - an.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + an.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
