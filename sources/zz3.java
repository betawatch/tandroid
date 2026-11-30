// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zz3 extends FrameLayout {
    public final /* synthetic */ x24 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(x24 x24Var, Context context) {
        super(context);
        this.a = x24Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x24 x24Var = this.a;
        c04 c04Var = x24Var.p0;
        if (view != x24Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, c04Var.getY() + c04Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
