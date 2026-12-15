// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xc5 extends yp {
    public final /* synthetic */ uf5 c;

    public xc5(uf5 uf5Var) {
        this.c = uf5Var;
    }

    @Override // yp
    public final int i(int i) {
        pf5 pf5Var;
        int i2;
        int i3;
        int i4 = uf5.q5 ? 6 : 2;
        if (uf5.r5 || i < (i2 = (pf5Var = this.c.E1).H) || i >= (i3 = pf5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!uf5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!uf5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
