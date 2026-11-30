// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class xz8 extends u91 implements kz5 {
    public final boolean a;

    public xz8(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // u91
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final kz5 getReflected() {
        if (this.a) {
            fhc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        hz5 compute = compute();
        if (compute != this) {
            return (kz5) compute;
        }
        throw new jy2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // u91
    public final hz5 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xz8) {
            xz8 xz8Var = (xz8) obj;
            return getOwner().equals(xz8Var.getOwner()) && getName().equals(xz8Var.getName()) && getSignature().equals(xz8Var.getSignature()) && xt5.a(getBoundReceiver(), xz8Var.getBoundReceiver());
        }
        if (obj instanceof kz5) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        hz5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
