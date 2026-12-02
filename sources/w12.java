// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x12 b;

    public /* synthetic */ w12(x12 x12Var, byte b) {
        this.a = b;
        this.b = x12Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        x12 x12Var = this.b;
        switch (b) {
            case 0:
                x12Var.g(canvas, rectF);
                break;
            case 1:
                ub9 ub9Var = (ub9) x12Var.y;
                int width = ub9Var.getWidth();
                int height = ub9Var.getHeight();
                if ((ub9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ub9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ub9Var.getClipToPadding()) {
                    canvas.clipRect(ub9Var.getPaddingLeft(), ub9Var.getPaddingTop(), width - ub9Var.getPaddingRight(), height - ub9Var.getPaddingBottom());
                }
                ub9Var.e(canvas, rectF);
                break;
            default:
                x12Var.f(canvas, rectF);
                break;
        }
    }
}
