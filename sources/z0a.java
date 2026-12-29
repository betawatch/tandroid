// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z0a extends in0 {
    public final RectF m0;

    public z0a(a1a a1aVar) {
        super(a1aVar, a1aVar, a1aVar);
        this.m0 = new RectF();
    }

    @Override // in0, android.graphics.drawable.Drawable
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
        p99.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
