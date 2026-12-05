// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wk3 extends dm {
    @Override // dm, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(pl.M(-2.0f), pl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
