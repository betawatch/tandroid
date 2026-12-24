// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z99 extends bi9 {
    public i13 f3;
    public ma9 g3;

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.g3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        i13 i13Var = this.f3;
        if (i13Var != null) {
            i13Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        ma9 ma9Var = this.g3;
        if (ma9Var != null) {
            ma9Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
