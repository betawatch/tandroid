// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wh7 extends t3b {
    public final Paint R0;
    public final /* synthetic */ f6c S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh7(Context context, f6c f6cVar) {
        super(context);
        this.S0 = f6cVar;
        this.R0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = j6c.u0(j6c.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - cm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + cm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
