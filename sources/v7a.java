// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v7a extends eo0 {
    public final RectF m0;

    public v7a(w7a w7aVar) {
        super(w7aVar, w7aVar, w7aVar);
        this.m0 = new RectF();
    }

    @Override // eo0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.V.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.m0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        uf9.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
