// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zb8 implements ya9 {
    public final /* synthetic */ wc8 a;

    public zb8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override // ya9
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        wc8 wc8Var = this.a;
        if (z) {
            rj.X(wc8Var.w2, wc8Var.v1, 1, new yw1(this, z, nb9Var, view));
        } else {
            wc8Var.f0(new ag7(this, view, nb9Var, z, z2));
        }
    }

    @Override // ya9
    public final boolean k() {
        return true;
    }

    @Override // ya9
    public final boolean m() {
        return this.a.I0();
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        wc8 wc8Var = this.a;
        Paint paint = wc8Var.h2;
        rp rpVar = wc8Var.J1;
        float f4 = -f2;
        float f5 = -f3;
        rpVar.j(f4, f5, wc8Var.getMeasuredWidth() + f4, wc8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) rpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) rpVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // ya9
    public final void s() {
        ((ljb) this.a.K1).b(false);
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }
}
