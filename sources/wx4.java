// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class wx4 extends jb1 implements vx4, c46 {
    private final int arity;
    private final int flags;

    public wx4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // jb1
    public a46 computeReflected() {
        pi9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wx4) {
            wx4 wx4Var = (wx4) obj;
            return getName().equals(wx4Var.getName()) && getSignature().equals(wx4Var.getSignature()) && this.flags == wx4Var.flags && this.arity == wx4Var.arity && vy5.a(getBoundReceiver(), wx4Var.getBoundReceiver()) && vy5.a(getOwner(), wx4Var.getOwner());
        }
        if (obj instanceof c46) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // vx4
    public int getArity() {
        return this.arity;
    }

    @Override // jb1
    public c46 getReflected() {
        a46 compute = compute();
        if (compute != this) {
            return (c46) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // c46
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // c46
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // c46
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // c46
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // c46
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        a46 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
