// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yfc extends ul {
    @Override // ul, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, gl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
