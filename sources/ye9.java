// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ye9 extends bn9 {
    public q23 j3;
    public lf9 k3;

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.k3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        q23 q23Var = this.j3;
        if (q23Var != null) {
            q23Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        lf9 lf9Var = this.k3;
        if (lf9Var != null) {
            lf9Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
