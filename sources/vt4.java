// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class vt4 extends u91 implements ut4, jz5 {
    private final int arity;
    private final int flags;

    public vt4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // u91
    public hz5 computeReflected() {
        hc9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vt4) {
            vt4 vt4Var = (vt4) obj;
            return getName().equals(vt4Var.getName()) && getSignature().equals(vt4Var.getSignature()) && this.flags == vt4Var.flags && this.arity == vt4Var.arity && xt5.a(getBoundReceiver(), vt4Var.getBoundReceiver()) && xt5.a(getOwner(), vt4Var.getOwner());
        }
        if (obj instanceof jz5) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // ut4
    public int getArity() {
        return this.arity;
    }

    @Override // u91
    public jz5 getReflected() {
        hz5 compute = compute();
        if (compute != this) {
            return (jz5) compute;
        }
        throw new jy2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // jz5
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // jz5
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // jz5
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // jz5
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // jz5
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        hz5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
