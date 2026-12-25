// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x16 extends x06 {
    public final /* synthetic */ g16 c;

    public x16(g16 g16Var) {
        this.c = g16Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g16 g16Var = this.c;
        switch (g16Var.d) {
            case 0:
                h68 h68Var = ((fq9) g16Var.e).e;
                tjf.j(i, h68Var.c);
                return new g68(h68Var, i);
            default:
                h68 h68Var2 = ((fq9) g16Var.e).e;
                tjf.j(i, h68Var2.c);
                return h68Var2.a[i];
        }
    }

    @Override // s06
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
