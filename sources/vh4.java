// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh4 implements jb9, kb9 {
    public final /* synthetic */ fi4 a;

    public /* synthetic */ vh4(fi4 fi4Var) {
        this.a = fi4Var;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        fi4 fi4Var = this.a;
        if (!fi4Var.K.b() || fi4Var.n || !fi4Var.K.k((di4) view)) {
            return false;
        }
        fi4Var.G.i1(true);
        return true;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        ai4 ai4Var;
        fi4 fi4Var = this.a;
        if (fi4Var.K.b()) {
            di4 di4Var = (di4) view;
            if (!fi4Var.n) {
                if (i != fi4Var.L || (ai4Var = fi4Var.K) == null) {
                    fi4Var.i(di4Var.b, i);
                    return;
                } else {
                    ai4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = gl.M(6.0f);
                RectF rectF = di4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                fi4Var.K.r(di4Var.b.a);
            }
        }
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
