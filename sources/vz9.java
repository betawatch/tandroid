// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vz9 extends rm0 {
    public final RectF l0;

    public vz9(wz9 wz9Var) {
        super(wz9Var, wz9Var, wz9Var);
        this.l0 = new RectF();
    }

    @Override // rm0, android.graphics.drawable.Drawable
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
        f89.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
