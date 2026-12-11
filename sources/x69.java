// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x69 extends ye9 {
    public y03 g3;
    public k79 h3;

    @Override // ye9, android.view.ViewGroup, android.view.View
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
        y03 y03Var = this.g3;
        if (y03Var != null) {
            y03Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        k79 k79Var = this.h3;
        if (k79Var != null) {
            k79Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
