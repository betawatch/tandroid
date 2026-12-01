// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wac extends qf4 {
    public final /* synthetic */ fbc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wac(fbc fbcVar, int i, vac vacVar) {
        super(5, i, vacVar);
        this.Y = fbcVar;
    }

    @Override // qf4
    public final boolean A1() {
        fbc fbcVar = this.Y;
        return fbcVar.n.getAdapter() == fbcVar.w;
    }

    @Override // b86
    public final boolean X0() {
        return ve6.a0;
    }

    @Override // s85, b86, jc9
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        int i2;
        View m;
        fbc fbcVar = this.Y;
        if (fbcVar.O) {
            return super.n0(i, qi2Var, vc9Var);
        }
        int i3 = 0;
        if (fbcVar.M != null) {
            return 0;
        }
        if (fbcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                vac vacVar = fbcVar.n;
                View q = q(i3);
                vacVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = fbcVar.r.m(i2)) != null && m.getTop() - i > gl.M(58.0f)) {
                i = m.getTop() - gl.M(58.0f);
            }
        }
        return super.n0(i, qi2Var, vc9Var);
    }

    @Override // s85, b86, jc9
    public final boolean x0() {
        return false;
    }
}
