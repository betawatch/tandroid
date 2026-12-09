// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zy9 extends qm0 {
    public final RectF l0;

    public zy9(az9 az9Var) {
        super(az9Var, az9Var, az9Var);
        this.l0 = new RectF();
    }

    @Override // qm0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.T.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.l0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        o79.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
