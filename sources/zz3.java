// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zz3 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d24 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz3(d24 d24Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = d24Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.a;
        d24 d24Var = this.b;
        switch (b) {
            case 0:
                yz3 yz3Var = d24Var.s0;
                if (view != d24Var.l0) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, yz3Var.getY() + yz3Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                ex3 ex3Var = d24Var.M;
                yz3 yz3Var2 = d24Var.c0;
                w04 w04Var = d24Var.T;
                if (view != w04Var && view != yz3Var2) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                float y = ex3Var.getY() + ex3Var.getMeasuredHeight() + 1.0f;
                if (view == w04Var && yz3Var2 != null) {
                    y = Math.max(y, yz3Var2.getY() + yz3Var2.getMeasuredHeight() + 1.0f);
                }
                canvas.clipRect(0.0f, y - (pm.M(16.0f) * d24Var.b.e), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
        }
    }
}
