// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z04 extends FrameLayout {
    public final /* synthetic */ x34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(x34 x34Var, Context context) {
        super(context);
        this.a = x34Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x34 x34Var = this.a;
        c14 c14Var = x34Var.p0;
        if (view != x34Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, c14Var.getY() + c14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
