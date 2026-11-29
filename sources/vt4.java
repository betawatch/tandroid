// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class vt4 extends ua1 implements ut4, bz5 {
    private final int arity;
    private final int flags;

    public vt4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ua1
    public zy5 computeReflected() {
        kb9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vt4) {
            vt4 vt4Var = (vt4) obj;
            return getName().equals(vt4Var.getName()) && getSignature().equals(vt4Var.getSignature()) && this.flags == vt4Var.flags && this.arity == vt4Var.arity && pt5.a(getBoundReceiver(), vt4Var.getBoundReceiver()) && pt5.a(getOwner(), vt4Var.getOwner());
        }
        if (obj instanceof bz5) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // ut4
    public int getArity() {
        return this.arity;
    }

    @Override // ua1
    public bz5 getReflected() {
        zy5 compute = compute();
        if (compute != this) {
            return (bz5) compute;
        }
        throw new ez2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // bz5
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // bz5
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // bz5
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // bz5
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // bz5
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        zy5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
