// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w0a extends o0a {
    public final Paint c0;

    public w0a(s1a s1aVar, Rect rect, int i) {
        super(s1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // o0a
    public final int J() {
        Rect rect = this.b;
        return cn.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // o0a
    public final int L() {
        return cn.M(32.0f);
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        s1a s1aVar = this.a;
        int i = s1aVar.C;
        int i2 = s1aVar.S;
        int i3 = i + i2 + s1aVar.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
        int u0 = d7c.u0(s1aVar.D() ? d7c.fl : d7c.el, s1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = cn.P;
        rectF.set(f, M, i5 + f, cn.M(1.0f) + M);
        canvas.drawRoundRect(rectF, cn.M(0.5f), cn.M(0.5f), paint);
    }
}
