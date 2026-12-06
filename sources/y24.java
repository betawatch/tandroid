// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y24 extends qp {
    public final /* synthetic */ w44 c;

    public y24(w44 w44Var) {
        this.c = w44Var;
    }

    @Override // qp
    public final int i(int i) {
        w44 w44Var = this.c;
        g34 g34Var = w44Var.S;
        x24 x24Var = w44Var.R;
        ie9 adapter = w44Var.Q.getAdapter();
        w34 w34Var = w44Var.T;
        if (adapter == w34Var) {
            int d = w34Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return x24Var.J;
            }
        } else if ((w44Var.e0 && i == 0) || i == g34Var.d || i == g34Var.c || i == g34Var.f || g34Var.r.indexOfKey(i) >= 0 || g34Var.w.indexOfKey(i) >= 0) {
            return x24Var.J;
        }
        return 1;
    }
}
