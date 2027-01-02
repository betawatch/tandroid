// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z95 extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ vb5 d;

    public /* synthetic */ z95(vb5 vb5Var, byte b) {
        this.c = b;
        this.d = vb5Var;
    }

    @Override // mq
    public final int i(int i) {
        qb5 qb5Var;
        int i2;
        int i3;
        byte b = this.c;
        vb5 vb5Var = this.d;
        switch (b) {
            case 0:
                int i4 = vb5.t5 ? 6 : 2;
                if (vb5.u5 || i < (i2 = (qb5Var = vb5Var.H1).K) || i >= (i3 = qb5Var.L)) {
                    return i4;
                }
                int i5 = i3 - i2;
                int i6 = (i != i3 - 1 || (!vb5.t5 && i5 % 2 == 0)) ? 1 : 2;
                if (!vb5.t5) {
                    return i6;
                }
                if (i5 == 1) {
                    return 6;
                }
                return i5 == 2 ? 3 : 2;
            default:
                int size = vb5Var.f4.e.size();
                if (size <= 1 || size == 2) {
                    return 6;
                }
                return (size != 3 || i == 0 || i == 1) ? 3 : 6;
        }
    }
}
