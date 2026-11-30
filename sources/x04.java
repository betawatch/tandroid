// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x04 extends FrameLayout {
    public final /* synthetic */ x24 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(x24 x24Var, Context context) {
        super(context);
        this.a = x24Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x24 x24Var = this.a;
        c14 c14Var = x24Var.J;
        xz3 xz3Var = x24Var.W;
        k14 k14Var = x24Var.Q;
        if (view != k14Var && view != xz3Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = c14Var.getY() + c14Var.getMeasuredHeight() + 1.0f;
        if (view == k14Var && xz3Var != null) {
            y = Math.max(y, xz3Var.getY() + xz3Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * x24Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
