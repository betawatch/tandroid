// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj4 implements tf9, uf9 {
    public final /* synthetic */ gk4 a;

    public /* synthetic */ wj4(gk4 gk4Var) {
        this.a = gk4Var;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        gk4 gk4Var = this.a;
        if (!gk4Var.K.b() || gk4Var.n || !gk4Var.K.f((ek4) view)) {
            return false;
        }
        gk4Var.G.i1(true);
        return true;
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        bk4 bk4Var;
        gk4 gk4Var = this.a;
        if (gk4Var.K.b()) {
            ek4 ek4Var = (ek4) view;
            if (!gk4Var.n) {
                if (i != gk4Var.L || (bk4Var = gk4Var.K) == null) {
                    gk4Var.i(ek4Var.b, i);
                    return;
                } else {
                    bk4Var.d();
                    return;
                }
            }
            if (i != 0) {
                int M = bm.M(6.0f);
                RectF rectF = ek4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                gk4Var.K.v(ek4Var.b.a);
            }
        }
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
