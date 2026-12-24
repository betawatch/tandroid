// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x1a extends p1a {
    public final Paint c0;

    public x1a(t2a t2aVar, Rect rect, int i) {
        super(t2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        return cn.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // p1a
    public final int L() {
        return cn.M(32.0f);
    }

    @Override // p1a
    public final void X(Canvas canvas) {
        t2a t2aVar = this.a;
        int i = t2aVar.C;
        int i2 = t2aVar.S;
        int i3 = i + i2 + t2aVar.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
        int u0 = l8c.u0(t2aVar.D() ? l8c.fl : l8c.el, t2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = cn.P;
        rectF.set(f, M, i5 + f, cn.M(1.0f) + M);
        canvas.drawRoundRect(rectF, cn.M(0.5f), cn.M(0.5f), paint);
    }
}
