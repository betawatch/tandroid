// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v91 extends View implements e8c {
    public Paint a;
    public Paint b;
    public float c;
    public io d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.f(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), this.a);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = l8c.H6;
            paint.setColor(l8c.v0(null, i, false));
            this.b.setColor(l8c.q1(0.2f, l8c.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
