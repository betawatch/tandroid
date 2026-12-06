// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w24 extends FrameLayout {
    public final /* synthetic */ w44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w24(w44 w44Var, Context context) {
        super(context);
        this.a = w44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w44 w44Var = this.a;
        b34 b34Var = w44Var.J;
        w14 w14Var = w44Var.W;
        j34 j34Var = w44Var.Q;
        if (view != j34Var && view != w14Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = b34Var.getY() + b34Var.getMeasuredHeight() + 1.0f;
        if (view == j34Var && w14Var != null) {
            y = Math.max(y, w14Var.getY() + w14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (ul.M(16.0f) * w44Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
