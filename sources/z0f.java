// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z0f extends li4 {
    public final /* synthetic */ g1f Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0f(g1f g1fVar, int i, qx qxVar) {
        super(5, i, qxVar);
        this.Y = g1fVar;
    }

    @Override // li4
    public final boolean A1() {
        g1f g1fVar = this.Y;
        return g1fVar.n.getAdapter() == g1fVar.w;
    }

    @Override // tb6
    public final boolean X0() {
        return ki6.a0;
    }

    @Override // nd5, tb6, vf9
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        int i2;
        View m;
        g1f g1fVar = this.Y;
        if (g1fVar.R) {
            return super.n0(i, ij2Var, hg9Var);
        }
        int i3 = 0;
        if (g1fVar.P != null) {
            return 0;
        }
        if (g1fVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qx qxVar = g1fVar.n;
                View q = q(i3);
                qxVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = g1fVar.r.m(i2)) != null && m.getTop() - i > nm.M(58.0f)) {
                i = m.getTop() - nm.M(58.0f);
            }
        }
        return super.n0(i, ij2Var, hg9Var);
    }

    @Override // nd5, tb6, vf9
    public final boolean x0() {
        return false;
    }
}
