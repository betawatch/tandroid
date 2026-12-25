// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w10 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ c20 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w10(c20 c20Var, Context context) {
        super(context);
        this.c = c20Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c20 c20Var = this.c;
        x10 x10Var = c20Var.U1;
        FrameLayout frameLayout = x10Var.b;
        RectF rectF = this.a;
        if (r4d.c(frameLayout, this, rectF)) {
            TextView textView = c20Var.V1;
            RectF rectF2 = this.b;
            if (r4d.c(textView, this, rectF2)) {
                float M = rectF2.right - cn.M(32.0f);
                float centerY = rectF2.centerY() - cn.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(cn.M(32.0f) / rectF.width(), cn.M(32.0f) / rectF.height());
                x10Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
