// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class w88 implements v79 {
    public final /* synthetic */ t98 a;

    public w88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override // v79
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        t98 t98Var = this.a;
        if (z) {
            jj.X(t98Var.s2, t98Var.r1, 1, new zv1(this, z, k89Var, view));
        } else {
            t98Var.d0(new vd7(this, view, k89Var, z, z2));
        }
    }

    @Override // v79
    public final boolean b() {
        return true;
    }

    @Override // v79
    public final boolean c() {
        return this.a.G0();
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        t98 t98Var = this.a;
        Paint paint = t98Var.d2;
        ep epVar = t98Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        epVar.j(f4, f5, t98Var.getMeasuredWidth() + f4, t98Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) epVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // v79
    public final void n() {
        ((agb) this.a.G1).b(false);
    }

    @Override // v79
    public final boolean q() {
        return false;
    }
}
