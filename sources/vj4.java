// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj4 implements sf9, tf9 {
    public final /* synthetic */ fk4 a;

    public /* synthetic */ vj4(fk4 fk4Var) {
        this.a = fk4Var;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        fk4 fk4Var = this.a;
        if (!fk4Var.K.b() || fk4Var.n || !fk4Var.K.f((dk4) view)) {
            return false;
        }
        fk4Var.G.i1(true);
        return true;
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        ak4 ak4Var;
        fk4 fk4Var = this.a;
        if (fk4Var.K.b()) {
            dk4 dk4Var = (dk4) view;
            if (!fk4Var.n) {
                if (i != fk4Var.L || (ak4Var = fk4Var.K) == null) {
                    fk4Var.i(dk4Var.b, i);
                    return;
                } else {
                    ak4Var.d();
                    return;
                }
            }
            if (i != 0) {
                int M = bm.M(6.0f);
                RectF rectF = dk4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                fk4Var.K.v(dk4Var.b.a);
            }
        }
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
