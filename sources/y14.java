// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y14 extends FrameLayout {
    public final /* synthetic */ w44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y14(w44 w44Var, Context context) {
        super(context);
        this.a = w44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w44 w44Var = this.a;
        b24 b24Var = w44Var.p0;
        if (view != w44Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, b24Var.getY() + b24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
