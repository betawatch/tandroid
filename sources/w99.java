// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class w99 extends u99 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u99
    public final void L0(Canvas canvas, RectF rectF, long j) {
        super.L0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v99) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    t5b t5bVar = (t5b) ((v99) childAt);
                    if (t5bVar.M) {
                        t5bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof v99) {
                v99 v99Var = (v99) getChildAt(i);
                canvas.save();
                canvas.translate(v99Var.getX(), v99Var.getY());
                t5b t5bVar = (t5b) v99Var;
                if (t5bVar.M) {
                    t5bVar.b(canvas, this);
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
