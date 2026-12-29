// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xf8 implements me9 {
    public final /* synthetic */ tg8 a;

    public xf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override // me9
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        tg8 tg8Var = this.a;
        if (z) {
            qk.X(tg8Var.g2, tg8Var.f1, 1, new xw1(this, z, af9Var, view));
        } else {
            tg8Var.X(new pj7(this, view, af9Var, z, z2));
        }
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        return this.a.A0();
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        tg8 tg8Var = this.a;
        Paint paint = tg8Var.R1;
        qq qqVar = tg8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        qqVar.l(f4, f5, tg8Var.getMeasuredWidth() + f4, tg8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) qqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) qqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // me9
    public final void b0() {
        ((cmb) this.a.u1).b(false);
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }
}
