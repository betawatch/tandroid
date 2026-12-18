// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w7d extends View {
    public l5b a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l5b l5bVar;
        if (this.b || (l5bVar = this.a) == null) {
            return;
        }
        l5bVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
