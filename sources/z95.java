// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z95 extends TextView {
    public final RectF a;
    public final /* synthetic */ jc5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z95(jc5 jc5Var, Context context) {
        super(context);
        this.b = jc5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
