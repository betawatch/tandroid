// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w1a extends p1a {
    public final Paint c0;

    public w1a(t2a t2aVar, Rect rect, int i) {
        super(t2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        return dg9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        return cn.M(32.0f) + rect.left + rect.right;
    }

    @Override // p1a
    public final void X(Canvas canvas) {
        t2a t2aVar = this.a;
        int u0 = l8c.u0(t2aVar.D() ? l8c.pl : l8c.ol, t2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -t2aVar.S;
        int i = t2aVar.C + t2aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (t2aVar.s) {
            r2 = cn.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, t2aVar.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = cn.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), cn.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
