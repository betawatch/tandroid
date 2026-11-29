// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class yib extends gy2 implements ut4 {
    private final int arity;

    public yib(int i, fy2 fy2Var) {
        super(fy2Var);
        this.arity = i;
    }

    @Override // ut4
    public int getArity() {
        return this.arity;
    }

    @Override // qg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        kb9.a.getClass();
        return lb9.a(this);
    }
}
