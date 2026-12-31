// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z87 extends kpa {
    public final Paint R0;
    public final /* synthetic */ wue S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z87(Context context, wue wueVar) {
        super(context);
        this.S0 = wueVar;
        this.R0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = ave.u0(ave.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - pm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + pm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
