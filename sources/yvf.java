// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yvf extends View {
    public bra a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bra braVar;
        if (this.b || (braVar = this.a) == null) {
            return;
        }
        braVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
