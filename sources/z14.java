// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z14 extends xo {
    public final /* synthetic */ x34 c;

    public z14(x34 x34Var) {
        this.c = x34Var;
    }

    @Override // xo
    public final int i(int i) {
        x34 x34Var = this.c;
        h24 h24Var = x34Var.S;
        y14 y14Var = x34Var.R;
        bc9 adapter = x34Var.Q.getAdapter();
        x24 x24Var = x34Var.T;
        if (adapter == x24Var) {
            int d = x24Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return y14Var.J;
            }
        } else if ((x34Var.e0 && i == 0) || i == h24Var.d || i == h24Var.c || i == h24Var.f || h24Var.r.indexOfKey(i) >= 0 || h24Var.w.indexOfKey(i) >= 0) {
            return y14Var.J;
        }
        return 1;
    }
}
