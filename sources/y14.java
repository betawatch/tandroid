// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class y14 extends xo {
    public final /* synthetic */ w34 c;

    public y14(w34 w34Var) {
        this.c = w34Var;
    }

    @Override // xo
    public final int i(int i) {
        w34 w34Var = this.c;
        g24 g24Var = w34Var.S;
        x14 x14Var = w34Var.R;
        cc9 adapter = w34Var.Q.getAdapter();
        w24 w24Var = w34Var.T;
        if (adapter == w24Var) {
            int d = w24Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return x14Var.J;
            }
        } else if ((w34Var.e0 && i == 0) || i == g24Var.d || i == g24Var.c || i == g24Var.f || g24Var.r.indexOfKey(i) >= 0 || g24Var.w.indexOfKey(i) >= 0) {
            return x14Var.J;
        }
        return 1;
    }
}
