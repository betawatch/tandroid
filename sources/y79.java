// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y79 extends ag9 {
    public l13 g3;
    public l89 h3;

    @Override // ag9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.h3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        l13 l13Var = this.g3;
        if (l13Var != null) {
            l13Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        l89 l89Var = this.h3;
        if (l89Var != null) {
            l89Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
