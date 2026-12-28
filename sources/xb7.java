// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xb7 extends hua {
    public final Paint R0;
    public final /* synthetic */ wie S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb7(Context context, wie wieVar) {
        super(context);
        this.S0 = wieVar;
        this.R0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = aje.u0(aje.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - nm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + nm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
