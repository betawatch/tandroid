// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vy0 extends FrameLayout implements iz0 {
    public final iz0 a;

    public vy0(iz0 iz0Var) {
        super(iz0Var.getContext());
        this.a = iz0Var;
    }

    @Override // iz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // iz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // iz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
