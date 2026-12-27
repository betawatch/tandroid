// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class wd9 extends qc1 implements z96 {
    public final boolean a;

    public wd9(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // qc1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final z96 getReflected() {
        if (this.a) {
            y5f.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        w96 compute = compute();
        if (compute != this) {
            return (z96) compute;
        }
        throw new o23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // qc1
    public final w96 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wd9) {
            wd9 wd9Var = (wd9) obj;
            return getOwner().equals(wd9Var.getOwner()) && getName().equals(wd9Var.getName()) && getSignature().equals(wd9Var.getSignature()) && i46.a(getBoundReceiver(), wd9Var.getBoundReceiver());
        }
        if (obj instanceof z96) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        w96 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
