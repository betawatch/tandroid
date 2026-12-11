// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xr9 extends qr9 {
    public final Paint Z;

    public xr9(us9 us9Var, Rect rect, int i) {
        super(us9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        return gp9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // qr9
    public final int L() {
        Rect rect = this.b;
        return am.M(32.0f) + rect.left + rect.right;
    }

    @Override // qr9
    public final void X(Canvas canvas) {
        us9 us9Var = this.a;
        int w0 = jwb.w0(us9Var.D() ? jwb.vl : jwb.ul, us9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        float f = -us9Var.S;
        int i = us9Var.C + us9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (us9Var.s) {
            r2 = am.U1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, us9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float U1 = am.U1((-1.0f) - (this.O != null ? r8.b.bottom : 0), am.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
