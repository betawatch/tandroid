// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class xb9 extends ub9 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ub9
    public final void N0(Canvas canvas, RectF rectF, long j) {
        super.N0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wb9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    y7b y7bVar = (y7b) ((wb9) childAt);
                    if (y7bVar.M) {
                        y7bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof wb9) {
                wb9 wb9Var = (wb9) getChildAt(i);
                canvas.save();
                canvas.translate(wb9Var.getX(), wb9Var.getY());
                y7b y7bVar = (y7b) wb9Var;
                if (y7bVar.M) {
                    y7bVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f3) {
            return;
        }
        super.invalidate();
        this.f3 = true;
    }
}
