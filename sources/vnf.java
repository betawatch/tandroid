// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vnf extends View {
    public txa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        txa txaVar;
        if (this.b || (txaVar = this.a) == null) {
            return;
        }
        txaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
