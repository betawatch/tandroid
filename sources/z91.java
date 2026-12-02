// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class z91 extends TextView {
    public final Paint a;
    public final /* synthetic */ stb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(Context context, stb stbVar) {
        super(context);
        this.b = stbVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = xtb.p1(0.8f, xtb.v0(xtb.z6, this.b));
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
