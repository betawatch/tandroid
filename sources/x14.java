// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x14 extends FrameLayout {
    public final /* synthetic */ x34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x14(x34 x34Var, Context context) {
        super(context);
        this.a = x34Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x34 x34Var = this.a;
        c24 c24Var = x34Var.J;
        x04 x04Var = x34Var.W;
        k24 k24Var = x34Var.Q;
        if (view != k24Var && view != x04Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = c24Var.getY() + c24Var.getMeasuredHeight() + 1.0f;
        if (view == k24Var && x04Var != null) {
            y = Math.max(y, x04Var.getY() + x04Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * x34Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
