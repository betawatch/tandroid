// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class y5b extends h6b {
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(etb.w0(null, etb.d6, false));
        }
        super.onDraw(canvas);
    }
}
