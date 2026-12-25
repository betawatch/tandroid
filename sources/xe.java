// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xe extends FrameLayout {
    public int a;
    public float b;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.b > 0.0f && Color.alpha(this.a) > 0) {
            canvas.drawColor(d7c.q1(this.b, this.a));
        }
        super.dispatchDraw(canvas);
    }
}
