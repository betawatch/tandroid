// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vb5 extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ rd5 d;

    public /* synthetic */ vb5(rd5 rd5Var, byte b) {
        this.c = b;
        this.d = rd5Var;
    }

    @Override // mq
    public final int i(int i) {
        md5 md5Var;
        int i2;
        int i3;
        byte b = this.c;
        rd5 rd5Var = this.d;
        switch (b) {
            case 0:
                int i4 = rd5.t5 ? 6 : 2;
                if (rd5.u5 || i < (i2 = (md5Var = rd5Var.H1).K) || i >= (i3 = md5Var.L)) {
                    return i4;
                }
                int i5 = i3 - i2;
                int i6 = (i != i3 - 1 || (!rd5.t5 && i5 % 2 == 0)) ? 1 : 2;
                if (!rd5.t5) {
                    return i6;
                }
                if (i5 == 1) {
                    return 6;
                }
                return i5 == 2 ? 3 : 2;
            default:
                int size = rd5Var.f4.e.size();
                if (size <= 1 || size == 2) {
                    return 6;
                }
                return (size != 3 || i == 0 || i == 1) ? 3 : 6;
        }
    }
}
