// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wd extends FrameLayout {
    public int a;
    public float b;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.b > 0.0f && Color.alpha(this.a) > 0) {
            canvas.drawColor(vxb.p1(this.b, this.a));
        }
        super.dispatchDraw(canvas);
    }
}
