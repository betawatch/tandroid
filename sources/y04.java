// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class y04 extends FrameLayout {
    public final /* synthetic */ w34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(w34 w34Var, Context context) {
        super(context);
        this.a = w34Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w34 w34Var = this.a;
        b14 b14Var = w34Var.p0;
        if (view != w34Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, b14Var.getY() + b14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
