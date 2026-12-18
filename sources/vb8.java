// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vb8 implements gk9 {
    public xn0 a;
    private final Path b = new Path();
    public final /* synthetic */ xn0 c;
    public final /* synthetic */ Paint d;
    public final /* synthetic */ ic8 e;

    public vb8(ic8 ic8Var, xn0 xn0Var, Paint paint) {
        this.e = ic8Var;
        this.c = xn0Var;
        this.d = paint;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        return false;
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        tn0 tn0Var;
        xn0 xn0Var = this.c;
        Paint paint2 = this.d;
        ic8 ic8Var = this.e;
        if (!z && (tn0Var = ic8Var.I1) != null && tn0Var.c()) {
            if (z) {
                xn0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            xn0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            xn0 xn0Var2 = this.a;
            if (xn0Var2 == null) {
                xn0Var2 = new xn0(ic8Var.I1, ic8Var.D1.getReactionsWindow().c, 0, false);
                this.a = xn0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xn0Var2.e(f4, f5, ic8Var.getMeasuredWidth() + f4, ic8Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xn0Var.e(f6, f7, ic8Var.getMeasuredWidth() + f6, ic8Var.getMeasuredHeight() + f7);
            paint = xn0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override // gk9
    public final boolean S() {
        return true;
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        ic8 ic8Var = this.e;
        tj9 tj9Var = ic8Var.E1;
        if (tj9Var == null) {
            return;
        }
        tj9Var.s(vk9Var, true);
        ic8Var.I0(false);
    }

    @Override // gk9
    public final void O() {
    }
}
