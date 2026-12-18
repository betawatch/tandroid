// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ c10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w00(c10 c10Var, Context context) {
        super(context);
        this.c = c10Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c10 c10Var = this.c;
        x00 x00Var = c10Var.U1;
        FrameLayout frameLayout = x00Var.b;
        RectF rectF = this.a;
        if (s3d.c(frameLayout, this, rectF)) {
            TextView textView = c10Var.V1;
            RectF rectF2 = this.b;
            if (s3d.c(textView, this, rectF2)) {
                float M = rectF2.right - cm.M(32.0f);
                float centerY = rectF2.centerY() - cm.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(cm.M(32.0f) / rectF.width(), cm.M(32.0f) / rectF.height());
                x00Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
