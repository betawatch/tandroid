// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yab extends ybb {
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(gyb.v0(null, gyb.X5, false));
        }
        super.onDraw(canvas);
    }
}
