// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wd extends FrameLayout {
    public int a;
    public float b;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.b > 0.0f && Color.alpha(this.a) > 0) {
            canvas.drawColor(gyb.p1(this.b, this.a));
        }
        super.dispatchDraw(canvas);
    }
}
