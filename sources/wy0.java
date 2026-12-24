// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wy0 extends FrameLayout implements jz0 {
    public final jz0 a;

    public wy0(jz0 jz0Var) {
        super(jz0Var.getContext());
        this.a = jz0Var;
    }

    @Override // jz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // jz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // jz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
