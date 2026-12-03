// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w97 extends ura {
    public final Paint N0;
    public final /* synthetic */ stb O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w97(Context context, stb stbVar) {
        super(context);
        this.O0 = stbVar;
        this.N0 = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = xtb.v0(xtb.K5, this.O0);
        Paint paint = this.N0;
        paint.setColor(v0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - ol.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + ol.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
