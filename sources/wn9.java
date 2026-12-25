// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class wn9 extends un9 {
    public boolean i3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        super.Q0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof vn9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    nlb nlbVar = (nlb) ((vn9) childAt);
                    if (nlbVar.P) {
                        nlbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.i3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof vn9) {
                vn9 vn9Var = (vn9) getChildAt(i);
                canvas.save();
                canvas.translate(vn9Var.getX(), vn9Var.getY());
                nlb nlbVar = (nlb) vn9Var;
                if (nlbVar.P) {
                    nlbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.i3) {
            return;
        }
        super.invalidate();
        this.i3 = true;
    }
}
