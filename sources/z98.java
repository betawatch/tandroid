// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class z98 implements x89 {
    public final /* synthetic */ xa8 a;

    public z98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override // x89
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        xa8 xa8Var = this.a;
        if (z) {
            ij.X(xa8Var.s2, xa8Var.r1, 1, new lw1(this, z, m99Var, view));
        } else {
            xa8Var.d0(new we7(this, view, m99Var, z, z2));
        }
    }

    @Override // x89
    public final boolean k() {
        return true;
    }

    @Override // x89
    public final boolean l() {
        return this.a.G0();
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        xa8 xa8Var = this.a;
        Paint paint = xa8Var.d2;
        dp dpVar = xa8Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        dpVar.j(f4, f5, xa8Var.getMeasuredWidth() + f4, xa8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) dpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) dpVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // x89
    public final void r() {
        ((ehb) this.a.G1).b(false);
    }

    @Override // x89
    public final boolean t() {
        return false;
    }
}
