// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vc5 extends yp {
    public final /* synthetic */ sf5 c;

    public vc5(sf5 sf5Var) {
        this.c = sf5Var;
    }

    @Override // yp
    public final int i(int i) {
        nf5 nf5Var;
        int i2;
        int i3;
        int i4 = sf5.q5 ? 6 : 2;
        if (sf5.r5 || i < (i2 = (nf5Var = this.c.E1).H) || i >= (i3 = nf5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!sf5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!sf5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
