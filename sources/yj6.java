// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yj6 {
    public final vj6 a;
    public final pge b = new pge(0.0f);
    public final pge c = new pge(0.0f);
    public final pge d = new pge(0.0f);
    public final pge e = new pge(0.0f);
    public final pge f = new pge(0.0f);
    public final pge g = new pge(0.0f);

    public yj6(zj6 zj6Var, vj6 vj6Var) {
        this.a = vj6Var;
    }

    public final void a(int i, boolean z) {
        pge pgeVar = this.c;
        pge pgeVar2 = this.b;
        if (z) {
            pgeVar2.c = i;
            pgeVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            pgeVar2.d(i);
            pgeVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
