// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x75 extends TextView {
    public final RectF a;
    public final /* synthetic */ ha5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x75(ha5 ha5Var, Context context) {
        super(context);
        this.b = ha5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.b.Z2);
        super.onDraw(canvas);
    }
}
