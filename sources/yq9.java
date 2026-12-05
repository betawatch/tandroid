// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yq9 extends rq9 {
    public final Paint Z;

    public yq9(vr9 vr9Var, Rect rect, int i) {
        super(vr9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        return io9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // rq9
    public final int L() {
        Rect rect = this.b;
        return pl.M(32.0f) + rect.left + rect.right;
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        vr9 vr9Var = this.a;
        int v0 = lvb.v0(vr9Var.D() ? lvb.xl : lvb.wl, vr9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -vr9Var.S;
        int i = vr9Var.C + vr9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (vr9Var.s) {
            r2 = pl.T1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, vr9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float T1 = pl.T1((-1.0f) - (this.O != null ? r8.b.bottom : 0), pl.M(6.0f), r2);
        canvas.drawRect(f, T1, f2, T1 + 1.0f, paint);
    }
}
