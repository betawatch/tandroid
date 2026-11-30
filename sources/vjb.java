// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class vjb extends lx2 implements ut4 {
    private final int arity;

    public vjb(int i, kx2 kx2Var) {
        super(kx2Var);
        this.arity = i;
    }

    @Override // ut4
    public int getArity() {
        return this.arity;
    }

    @Override // qf0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        hc9.a.getClass();
        return ic9.a(this);
    }
}
