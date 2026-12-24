// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xd5 extends TextView {
    public final RectF a;
    public final /* synthetic */ jg5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd5(jg5 jg5Var, Context context) {
        super(context);
        this.b = jg5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
