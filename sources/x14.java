// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class x14 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ r44 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x14(r44 r44Var, Context context, boolean z) {
        super(context);
        this.b = r44Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r44 r44Var = this.b;
        e24 e24Var = r44Var.C0;
        z14 z14Var = r44Var.E0;
        d24 d24Var = r44Var.H0;
        if (this.a || !(view == z14Var || view == d24Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = e24Var.getY() + e24Var.getMeasuredHeight() + 1.0f;
        if (view == z14Var) {
            y = Math.max(y, d24Var.getY() + d24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (ol.M(16.0f) * r44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r44 r44Var = this.b;
        r44Var.L0 = true;
        r44Var.Z();
        k24 k24Var = r44Var.U0;
        if (k24Var != null) {
            k24Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r44 r44Var = this.b;
        r44Var.L0 = false;
        r44Var.Z();
        k24 k24Var = r44Var.U0;
        if (k24Var != null) {
            k24Var.a();
        }
    }
}
