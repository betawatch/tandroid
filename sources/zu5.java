// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zu5 extends bu5 {
    public final /* synthetic */ ku5 c;

    public zu5(ku5 ku5Var) {
        this.c = ku5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ku5 ku5Var = this.c;
        switch (ku5Var.d) {
            case 0:
                cy7 cy7Var = ((jh9) ku5Var.e).e;
                g5f.j(i, cy7Var.c);
                return new by7(cy7Var, i);
            default:
                cy7 cy7Var2 = ((jh9) ku5Var.e).e;
                g5f.j(i, cy7Var2.c);
                return cy7Var2.a[i];
        }
    }

    @Override // vt5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
