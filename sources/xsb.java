// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xsb extends uz7 {
    public final /* synthetic */ ysb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xsb(ysb ysbVar, Context context) {
        super(13, null, context);
        this.z0 = ysbVar;
    }

    @Override // uz7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = p0c.v0(null, p0c.d5, false);
        ysb ysbVar = this.z0;
        Paint paint = ysbVar.e;
        if (v0 != ysbVar.a) {
            ysbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(p0c.v0(null, p0c.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
