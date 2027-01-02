// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zcf extends pe4 {
    public final /* synthetic */ ddf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zcf(ddf ddfVar, int i, mx mxVar) {
        super(5, i, mxVar);
        this.Y = ddfVar;
    }

    @Override // pe4
    public final boolean A1() {
        ddf ddfVar = this.Y;
        return ddfVar.n.getAdapter() == ddfVar.w;
    }

    @Override // h66
    public final boolean X0() {
        return md6.a0;
    }

    @Override // z85, h66, k89
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
        int i2;
        View m;
        ddf ddfVar = this.Y;
        if (ddfVar.R) {
            return super.n0(i, bh2Var, w89Var);
        }
        int i3 = 0;
        if (ddfVar.P != null) {
            return 0;
        }
        if (ddfVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                mx mxVar = ddfVar.n;
                View q = q(i3);
                mxVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = ddfVar.r.m(i2)) != null && m.getTop() - i > pm.M(58.0f)) {
                i = m.getTop() - pm.M(58.0f);
            }
        }
        return super.n0(i, bh2Var, w89Var);
    }

    @Override // z85, h66, k89
    public final boolean x0() {
        return false;
    }
}
