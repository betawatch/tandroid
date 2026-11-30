// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y88 implements v79 {
    public final /* synthetic */ t98 a;

    public y88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override // v79
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        qf7 qf7Var = new qf7(this, k89Var, view, (byte) 29);
        if (z) {
            qf7Var.run();
        } else {
            this.a.d0(qf7Var);
        }
    }

    @Override // v79
    public final boolean b() {
        return true;
    }

    @Override // v79
    public final boolean c() {
        ((agb) this.a.G1).b(false);
        return false;
    }

    @Override // v79
    public final boolean q() {
        return false;
    }

    @Override // v79
    public final void n() {
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
