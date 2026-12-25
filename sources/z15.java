// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class z15 extends uc1 implements y15, da6 {
    private final int arity;
    private final int flags;

    public z15(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // uc1
    public ba6 computeReflected() {
        ip9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z15) {
            z15 z15Var = (z15) obj;
            return getName().equals(z15Var.getName()) && getSignature().equals(z15Var.getSignature()) && this.flags == z15Var.flags && this.arity == z15Var.arity && n46.a(getBoundReceiver(), z15Var.getBoundReceiver()) && n46.a(getOwner(), z15Var.getOwner());
        }
        if (obj instanceof da6) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // y15
    public int getArity() {
        return this.arity;
    }

    @Override // uc1
    public da6 getReflected() {
        ba6 compute = compute();
        if (compute != this) {
            return (da6) compute;
        }
        throw new u23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // da6
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // da6
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // da6
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // da6
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // da6
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ba6 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
