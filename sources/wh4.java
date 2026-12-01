// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh4 implements ib9, jb9 {
    public final /* synthetic */ gi4 a;

    public /* synthetic */ wh4(gi4 gi4Var) {
        this.a = gi4Var;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        gi4 gi4Var = this.a;
        if (!gi4Var.K.b() || gi4Var.n || !gi4Var.K.k((ei4) view)) {
            return false;
        }
        gi4Var.G.i1(true);
        return true;
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        bi4 bi4Var;
        gi4 gi4Var = this.a;
        if (gi4Var.K.b()) {
            ei4 ei4Var = (ei4) view;
            if (!gi4Var.n) {
                if (i != gi4Var.L || (bi4Var = gi4Var.K) == null) {
                    gi4Var.i(ei4Var.b, i);
                    return;
                } else {
                    bi4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = gl.M(6.0f);
                RectF rectF = ei4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                gi4Var.K.r(ei4Var.b.a);
            }
        }
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
