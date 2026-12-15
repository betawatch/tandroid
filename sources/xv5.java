// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xv5 extends zu5 {
    public final /* synthetic */ iv5 c;

    public xv5(iv5 iv5Var) {
        this.c = iv5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        iv5 iv5Var = this.c;
        switch (iv5Var.d) {
            case 0:
                dz7 dz7Var = ((pi9) iv5Var.e).e;
                m7f.j(i, dz7Var.c);
                return new cz7(dz7Var, i);
            default:
                dz7 dz7Var2 = ((pi9) iv5Var.e).e;
                m7f.j(i, dz7Var2.c);
                return dz7Var2.a[i];
        }
    }

    @Override // tu5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
