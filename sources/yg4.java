// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg4 implements ga9, ha9 {
    public final /* synthetic */ ih4 a;

    public /* synthetic */ yg4(ih4 ih4Var) {
        this.a = ih4Var;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        ih4 ih4Var = this.a;
        if (!ih4Var.K.b() || ih4Var.n || !ih4Var.K.f((gh4) view)) {
            return false;
        }
        ih4Var.G.h1(true);
        return true;
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        dh4 dh4Var;
        ih4 ih4Var = this.a;
        if (ih4Var.K.b()) {
            gh4 gh4Var = (gh4) view;
            if (!ih4Var.n) {
                if (i != ih4Var.L || (dh4Var = ih4Var.K) == null) {
                    ih4Var.i(gh4Var.b, i);
                    return;
                } else {
                    dh4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = hl.M(6.0f);
                RectF rectF = gh4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                ih4Var.K.j(gh4Var.b.a);
            }
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
