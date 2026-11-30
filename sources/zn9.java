// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zn9 extends sn9 {
    public final Paint Z;

    public zn9(wo9 wo9Var, Rect rect, int i) {
        super(wo9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return jl9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        return hl.M(32.0f) + rect.left + rect.right;
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        wo9 wo9Var = this.a;
        int v0 = xrb.v0(wo9Var.D() ? xrb.xl : xrb.wl, wo9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f = -wo9Var.S;
        int i = wo9Var.C + wo9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (wo9Var.s) {
            r2 = hl.S1(this.U ? 1.0f : 0.0f, this.T ? 1.0f : 0.0f, wo9Var.t);
        } else if (this.T) {
            r2 = 1.0f;
        }
        float S1 = hl.S1((-1.0f) - (this.O != null ? r8.b.bottom : 0), hl.M(6.0f), r2);
        canvas.drawRect(f, S1, f2, S1 + 1.0f, paint);
    }
}
