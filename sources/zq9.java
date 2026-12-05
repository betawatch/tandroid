// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zq9 extends rq9 {
    public final Paint Z;

    public zq9(vr9 vr9Var, Rect rect, int i) {
        super(vr9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        return pl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // rq9
    public final int L() {
        return pl.M(32.0f);
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        vr9 vr9Var = this.a;
        int i = vr9Var.C;
        int i2 = vr9Var.S;
        int i3 = i + i2 + vr9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (pl.M(12.0f) - pl.M(1.0f)) / 2.0f;
        int v0 = lvb.v0(vr9Var.D() ? lvb.nl : lvb.ml, vr9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = pl.P;
        rectF.set(f, M, i5 + f, pl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, pl.M(0.5f), pl.M(0.5f), paint);
    }
}
