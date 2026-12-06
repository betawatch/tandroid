// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xuc extends View {
    public kva a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kva kvaVar;
        if (this.b || (kvaVar = this.a) == null) {
            return;
        }
        kvaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
