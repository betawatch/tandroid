// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vp9 extends np9 {
    public final Paint Z;

    public vp9(rq9 rq9Var, Rect rect, int i) {
        super(rq9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return pl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // np9
    public final int L() {
        return pl.M(32.0f);
    }

    @Override // np9
    public final void X(Canvas canvas) {
        rq9 rq9Var = this.a;
        int i = rq9Var.C;
        int i2 = rq9Var.S;
        int i3 = i + i2 + rq9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (pl.M(12.0f) - pl.M(1.0f)) / 2.0f;
        int v0 = wtb.v0(rq9Var.D() ? wtb.nl : wtb.ml, rq9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = pl.P;
        rectF.set(f, M, i5 + f, pl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, pl.M(0.5f), pl.M(0.5f), paint);
    }
}
