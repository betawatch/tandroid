// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class zv4 extends ya1 implements yv4, q16 {
    private final int arity;
    private final int flags;

    public zv4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ya1
    public o16 computeReflected() {
        rf9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zv4) {
            zv4 zv4Var = (zv4) obj;
            return getName().equals(zv4Var.getName()) && getSignature().equals(zv4Var.getSignature()) && this.flags == zv4Var.flags && this.arity == zv4Var.arity && dw5.a(getBoundReceiver(), zv4Var.getBoundReceiver()) && dw5.a(getOwner(), zv4Var.getOwner());
        }
        if (obj instanceof q16) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // yv4
    public int getArity() {
        return this.arity;
    }

    @Override // ya1
    public q16 getReflected() {
        o16 compute = compute();
        if (compute != this) {
            return (q16) compute;
        }
        throw new a03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // q16
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // q16
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // q16
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // q16
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // q16
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        o16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
