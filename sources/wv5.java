// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wv5 extends yu5 {
    public final /* synthetic */ hv5 c;

    public wv5(hv5 hv5Var) {
        this.c = hv5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hv5 hv5Var = this.c;
        switch (hv5Var.d) {
            case 0:
                cz7 cz7Var = ((oi9) hv5Var.e).e;
                k7f.j(i, cz7Var.c);
                return new bz7(cz7Var, i);
            default:
                cz7 cz7Var2 = ((oi9) hv5Var.e).e;
                k7f.j(i, cz7Var2.c);
                return cz7Var2.a[i];
        }
    }

    @Override // su5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
