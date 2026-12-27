// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class we extends FrameLayout {
    public int a;
    public float b;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.b > 0.0f && Color.alpha(this.a) > 0) {
            canvas.drawColor(fqd.q1(this.b, this.a));
        }
        super.dispatchDraw(canvas);
    }
}
