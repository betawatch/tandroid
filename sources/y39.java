// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y39 extends rb9 {
    public cz2 i3;
    public n49 j3;

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.j3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        cz2 cz2Var = this.i3;
        if (cz2Var != null) {
            cz2Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        n49 n49Var = this.j3;
        if (n49Var != null) {
            n49Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
