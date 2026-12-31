// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ycf extends ig4 {
    public final /* synthetic */ edf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycf(edf edfVar, int i, mx mxVar) {
        super(5, i, mxVar);
        this.Y = edfVar;
    }

    @Override // ig4
    public final boolean A1() {
        edf edfVar = this.Y;
        return edfVar.n.getAdapter() == edfVar.w;
    }

    @Override // l86
    public final boolean X0() {
        return rf6.a0;
    }

    @Override // va5, l86, cc9
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        int i2;
        View m;
        edf edfVar = this.Y;
        if (edfVar.R) {
            return super.n0(i, xh2Var, oc9Var);
        }
        int i3 = 0;
        if (edfVar.P != null) {
            return 0;
        }
        if (edfVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                mx mxVar = edfVar.n;
                View q = q(i3);
                mxVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = edfVar.r.m(i2)) != null && m.getTop() - i > pm.M(58.0f)) {
                i = m.getTop() - pm.M(58.0f);
            }
        }
        return super.n0(i, xh2Var, oc9Var);
    }

    @Override // va5, l86, cc9
    public final boolean x0() {
        return false;
    }
}
