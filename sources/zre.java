// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zre extends View {
    public b6b a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b6b b6bVar;
        if (this.b || (b6bVar = this.a) == null) {
            return;
        }
        b6bVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
