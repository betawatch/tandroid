// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w8d extends View {
    public i6b a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        i6b i6bVar;
        if (this.b || (i6bVar = this.a) == null) {
            return;
        }
        i6bVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
