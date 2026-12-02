// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wk3 extends cm {
    @Override // cm, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(ol.M(-2.0f), ol.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
