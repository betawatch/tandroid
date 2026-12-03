// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
