// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y24 extends FrameLayout {
    public final /* synthetic */ y44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y24(y44 y44Var, Context context) {
        super(context);
        this.a = y44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y44 y44Var = this.a;
        d34 d34Var = y44Var.J;
        z14 z14Var = y44Var.W;
        l34 l34Var = y44Var.Q;
        if (view != l34Var && view != z14Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = d34Var.getY() + d34Var.getMeasuredHeight() + 1.0f;
        if (view == l34Var && z14Var != null) {
            y = Math.max(y, z14Var.getY() + z14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (am.M(16.0f) * y44Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
