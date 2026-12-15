// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zv5 extends bv5 {
    public final /* synthetic */ kv5 c;

    public zv5(kv5 kv5Var) {
        this.c = kv5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kv5 kv5Var = this.c;
        switch (kv5Var.d) {
            case 0:
                fz7 fz7Var = ((ri9) kv5Var.e).e;
                o7f.j(i, fz7Var.c);
                return new ez7(fz7Var, i);
            default:
                fz7 fz7Var2 = ((ri9) kv5Var.e).e;
                o7f.j(i, fz7Var2.c);
                return fz7Var2.a[i];
        }
    }

    @Override // vu5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
