// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wi5 extends zq {
    public final /* synthetic */ ul5 c;

    public wi5(ul5 ul5Var) {
        this.c = ul5Var;
    }

    @Override // zq
    public final int i(int i) {
        pl5 pl5Var;
        int i2;
        int i3;
        int i4 = ul5.t5 ? 6 : 2;
        if (ul5.u5 || i < (i2 = (pl5Var = this.c.H1).K) || i >= (i3 = pl5Var.L)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!ul5.t5 && i5 % 2 == 0)) ? 1 : 2;
        if (!ul5.t5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
