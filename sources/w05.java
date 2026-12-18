// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class w05 extends xb1 implements v05, y86 {
    private final int arity;
    private final int flags;

    public w05(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // xb1
    public w86 computeReflected() {
        po9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w05) {
            w05 w05Var = (w05) obj;
            return getName().equals(w05Var.getName()) && getSignature().equals(w05Var.getSignature()) && this.flags == w05Var.flags && this.arity == w05Var.arity && j36.a(getBoundReceiver(), w05Var.getBoundReceiver()) && j36.a(getOwner(), w05Var.getOwner());
        }
        if (obj instanceof y86) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // v05
    public int getArity() {
        return this.arity;
    }

    @Override // xb1
    public y86 getReflected() {
        w86 compute = compute();
        if (compute != this) {
            return (y86) compute;
        }
        throw new u13("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // y86
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // y86
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // y86
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // y86
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // y86
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        w86 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
