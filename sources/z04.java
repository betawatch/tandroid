// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z04 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t34 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(t34 t34Var, Context context, boolean z) {
        super(context);
        this.b = t34Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t34 t34Var = this.b;
        g14 g14Var = t34Var.C0;
        b14 b14Var = t34Var.E0;
        f14 f14Var = t34Var.H0;
        if (this.a || !(view == b14Var || view == f14Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = g14Var.getY() + g14Var.getMeasuredHeight() + 1.0f;
        if (view == b14Var) {
            y = Math.max(y, f14Var.getY() + f14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (hm.L(16.0f) * t34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t34 t34Var = this.b;
        t34Var.L0 = true;
        t34Var.Z();
        m14 m14Var = t34Var.U0;
        if (m14Var != null) {
            m14Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t34 t34Var = this.b;
        t34Var.L0 = false;
        t34Var.Z();
        m14 m14Var = t34Var.U0;
        if (m14Var != null) {
            m14Var.a();
        }
    }
}
