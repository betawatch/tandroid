// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xb1 extends TextView {
    public final Paint a;
    public final /* synthetic */ krd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(Context context, krd krdVar) {
        super(context);
        this.b = krdVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = ord.q1(0.8f, ord.u0(ord.t6, this.b));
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
