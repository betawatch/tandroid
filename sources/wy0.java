// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wy0 extends FrameLayout implements kz0 {
    public final kz0 a;

    public wy0(kz0 kz0Var) {
        super(kz0Var.getContext());
        this.a = kz0Var;
    }

    @Override // kz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // kz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // kz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
