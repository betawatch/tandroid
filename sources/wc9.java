// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wc9 extends pc1 implements x96 {
    public final boolean a;

    public wc9(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // pc1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final x96 getReflected() {
        if (this.a) {
            j4f.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        u96 compute = compute();
        if (compute != this) {
            return (x96) compute;
        }
        throw new n23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // pc1
    public final u96 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wc9) {
            wc9 wc9Var = (wc9) obj;
            return getOwner().equals(wc9Var.getOwner()) && getName().equals(wc9Var.getName()) && getSignature().equals(wc9Var.getSignature()) && g46.a(getBoundReceiver(), wc9Var.getBoundReceiver());
        }
        if (obj instanceof x96) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        u96 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
