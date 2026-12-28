// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vx4 extends ib1 implements ux4, b46 {
    private final int arity;
    private final int flags;

    public vx4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ib1
    public z36 computeReflected() {
        xg9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vx4) {
            vx4 vx4Var = (vx4) obj;
            return getName().equals(vx4Var.getName()) && getSignature().equals(vx4Var.getSignature()) && this.flags == vx4Var.flags && this.arity == vx4Var.arity && uy5.a(getBoundReceiver(), vx4Var.getBoundReceiver()) && uy5.a(getOwner(), vx4Var.getOwner());
        }
        if (obj instanceof b46) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // ux4
    public int getArity() {
        return this.arity;
    }

    @Override // ib1
    public b46 getReflected() {
        z36 compute = compute();
        if (compute != this) {
            return (b46) compute;
        }
        throw new tz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // b46
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // b46
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // b46
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // b46
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // b46
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        z36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
