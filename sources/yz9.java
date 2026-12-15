// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yz9 extends rm0 {
    public final RectF l0;

    public yz9(zz9 zz9Var) {
        super(zz9Var, zz9Var, zz9Var);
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
        i89.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
