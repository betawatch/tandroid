// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wt5 extends ys5 {
    public final /* synthetic */ ht5 c;

    public wt5(ht5 ht5Var) {
        this.c = ht5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ht5 ht5Var = this.c;
        switch (ht5Var.d) {
            case 0:
                kx7 kx7Var = ((og9) ht5Var.e).e;
                u4f.j(i, kx7Var.c);
                return new jx7(kx7Var, i);
            default:
                kx7 kx7Var2 = ((og9) ht5Var.e).e;
                u4f.j(i, kx7Var2.c);
                return kx7Var2.a[i];
        }
    }

    @Override // ss5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
