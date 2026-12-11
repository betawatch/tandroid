// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yr9 extends qr9 {
    public final Paint Z;

    public yr9(us9 us9Var, Rect rect, int i) {
        super(us9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        return am.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // qr9
    public final int L() {
        return am.M(32.0f);
    }

    @Override // qr9
    public final void X(Canvas canvas) {
        us9 us9Var = this.a;
        int i = us9Var.C;
        int i2 = us9Var.S;
        int i3 = i + i2 + us9Var.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (am.M(12.0f) - am.M(1.0f)) / 2.0f;
        int w0 = jwb.w0(us9Var.D() ? jwb.ll : jwb.kl, us9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        RectF rectF = am.P;
        rectF.set(f, M, i5 + f, am.M(1.0f) + M);
        canvas.drawRoundRect(rectF, am.M(0.5f), am.M(0.5f), paint);
    }
}
