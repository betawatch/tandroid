// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yc5 extends yp {
    public final /* synthetic */ vf5 c;

    public yc5(vf5 vf5Var) {
        this.c = vf5Var;
    }

    @Override // yp
    public final int i(int i) {
        qf5 qf5Var;
        int i2;
        int i3;
        int i4 = vf5.q5 ? 6 : 2;
        if (vf5.r5 || i < (i2 = (qf5Var = this.c.E1).H) || i >= (i3 = qf5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!vf5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!vf5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
