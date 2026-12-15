// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zpb extends rz2 implements qw4 {
    private final int arity;

    public zpb(int i, qz2 qz2Var) {
        super(qz2Var);
        this.arity = i;
    }

    @Override // qw4
    public int getArity() {
        return this.arity;
    }

    @Override // yg0
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        rh9.a.getClass();
        return sh9.a(this);
    }
}
