// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ya5 extends qp {
    public final /* synthetic */ td5 c;

    public ya5(td5 td5Var) {
        this.c = td5Var;
    }

    @Override // qp
    public final int i(int i) {
        int size = this.c.c4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
