// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xq5 extends xp5 {
    public final /* synthetic */ gq5 c;

    public xq5(gq5 gq5Var) {
        this.c = gq5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gq5 gq5Var = this.c;
        switch (gq5Var.d) {
            case 0:
                st7 st7Var = ((ja9) gq5Var.e).e;
                d7i.j(i, st7Var.c);
                return new rt7(st7Var, i);
            default:
                st7 st7Var2 = ((ja9) gq5Var.e).e;
                d7i.j(i, st7Var2.c);
                return st7Var2.a[i];
        }
    }

    @Override // tp5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
