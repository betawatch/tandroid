// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class va5 extends qp {
    public final /* synthetic */ td5 c;

    public va5(td5 td5Var) {
        this.c = td5Var;
    }

    @Override // qp
    public final int i(int i) {
        od5 od5Var;
        int i2;
        int i3;
        int i4 = td5.q5 ? 6 : 2;
        if (td5.r5 || i < (i2 = (od5Var = this.c.E1).H) || i >= (i3 = od5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!td5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!td5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
