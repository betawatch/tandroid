// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg4 implements j99, k99 {
    public final /* synthetic */ kh4 a;

    public /* synthetic */ zg4(kh4 kh4Var) {
        this.a = kh4Var;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        kh4 kh4Var = this.a;
        if (!kh4Var.K.b() || kh4Var.n || !kh4Var.K.f((ih4) view)) {
            return false;
        }
        kh4Var.G.g1(true);
        return true;
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        fh4 fh4Var;
        kh4 kh4Var = this.a;
        if (kh4Var.K.b()) {
            ih4 ih4Var = (ih4) view;
            if (!kh4Var.n) {
                if (i != kh4Var.L || (fh4Var = kh4Var.K) == null) {
                    kh4Var.i(ih4Var.b, i);
                    return;
                } else {
                    fh4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int L = hm.L(6.0f);
                RectF rectF = ih4Var.f;
                float f3 = L;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                kh4Var.K.j(ih4Var.b.a);
            }
        }
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
