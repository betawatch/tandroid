// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class zw4 extends db1 implements yw4, f46 {
    private final int arity;
    private final int flags;

    public zw4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // db1
    public d46 computeReflected() {
        pj9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zw4) {
            zw4 zw4Var = (zw4) obj;
            return getName().equals(zw4Var.getName()) && getSignature().equals(zw4Var.getSignature()) && this.flags == zw4Var.flags && this.arity == zw4Var.arity && ry5.a(getBoundReceiver(), zw4Var.getBoundReceiver()) && ry5.a(getOwner(), zw4Var.getOwner());
        }
        if (obj instanceof f46) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // yw4
    public int getArity() {
        return this.arity;
    }

    @Override // db1
    public f46 getReflected() {
        d46 compute = compute();
        if (compute != this) {
            return (f46) compute;
        }
        throw new m03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // f46
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // f46
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // f46
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // f46
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // f46
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        d46 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
