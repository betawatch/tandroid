// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x64 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p94 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x64(p94 p94Var, Context context, boolean z) {
        super(context);
        this.b = p94Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p94 p94Var = this.b;
        d74 d74Var = p94Var.F0;
        z64 z64Var = p94Var.H0;
        c74 c74Var = p94Var.K0;
        if (this.a || !(view == z64Var || view == c74Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = d74Var.getY() + d74Var.getMeasuredHeight() + 1.0f;
        if (view == z64Var) {
            y = Math.max(y, c74Var.getY() + c74Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (cn.M(16.0f) * p94Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p94 p94Var = this.b;
        p94Var.O0 = true;
        p94Var.Y();
        j74 j74Var = p94Var.X0;
        if (j74Var != null) {
            j74Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p94 p94Var = this.b;
        p94Var.O0 = false;
        p94Var.Y();
        j74 j74Var = p94Var.X0;
        if (j74Var != null) {
            j74Var.a();
        }
    }
}
