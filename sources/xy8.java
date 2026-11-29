// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class xy8 extends ua1 implements cz5 {
    public final boolean a;

    public xy8(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ua1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cz5 getReflected() {
        if (this.a) {
            xjc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        zy5 compute = compute();
        if (compute != this) {
            return (cz5) compute;
        }
        throw new ez2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ua1
    public final zy5 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xy8) {
            xy8 xy8Var = (xy8) obj;
            return getOwner().equals(xy8Var.getOwner()) && getName().equals(xy8Var.getName()) && getSignature().equals(xy8Var.getSignature()) && pt5.a(getBoundReceiver(), xy8Var.getBoundReceiver());
        }
        if (obj instanceof cz5) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        zy5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
