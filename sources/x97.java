// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x97 extends ura {
    public final Paint N0;
    public final /* synthetic */ stb O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x97(Context context, stb stbVar) {
        super(context);
        this.O0 = stbVar;
        this.N0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.K5, this.O0);
        Paint paint = this.N0;
        paint.setColor(v0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - pl.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + pl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
