// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zac extends pf4 {
    public final /* synthetic */ ibc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zac(ibc ibcVar, int i, yac yacVar) {
        super(5, i, yacVar);
        this.Y = ibcVar;
    }

    @Override // pf4
    public final boolean A1() {
        ibc ibcVar = this.Y;
        return ibcVar.n.getAdapter() == ibcVar.w;
    }

    @Override // a86
    public final boolean X0() {
        return ue6.a0;
    }

    @Override // r85, a86, kc9
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        int i2;
        View m;
        ibc ibcVar = this.Y;
        if (ibcVar.O) {
            return super.n0(i, qi2Var, wc9Var);
        }
        int i3 = 0;
        if (ibcVar.M != null) {
            return 0;
        }
        if (ibcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                yac yacVar = ibcVar.n;
                View q = q(i3);
                yacVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = ibcVar.r.m(i2)) != null && m.getTop() - i > gl.M(58.0f)) {
                i = m.getTop() - gl.M(58.0f);
            }
        }
        return super.n0(i, qi2Var, wc9Var);
    }

    @Override // r85, a86, kc9
    public final boolean x0() {
        return false;
    }
}
