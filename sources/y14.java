// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y14 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ s44 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y14(s44 s44Var, Context context, boolean z) {
        super(context);
        this.b = s44Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s44 s44Var = this.b;
        f24 f24Var = s44Var.C0;
        a24 a24Var = s44Var.E0;
        e24 e24Var = s44Var.H0;
        if (this.a || !(view == a24Var || view == e24Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = f24Var.getY() + f24Var.getMeasuredHeight() + 1.0f;
        if (view == a24Var) {
            y = Math.max(y, e24Var.getY() + e24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (pl.M(16.0f) * s44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s44 s44Var = this.b;
        s44Var.L0 = true;
        s44Var.Z();
        l24 l24Var = s44Var.U0;
        if (l24Var != null) {
            l24Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s44 s44Var = this.b;
        s44Var.L0 = false;
        s44Var.Z();
        l24 l24Var = s44Var.U0;
        if (l24Var != null) {
            l24Var.a();
        }
    }
}
