// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class z29 extends ta1 implements m16 {
    public final boolean a;

    public z29(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ta1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m16 getReflected() {
        if (this.a) {
            ucc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        j16 compute = compute();
        if (compute != this) {
            return (m16) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ta1
    public final j16 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z29) {
            z29 z29Var = (z29) obj;
            return getOwner().equals(z29Var.getOwner()) && getName().equals(z29Var.getName()) && getSignature().equals(z29Var.getSignature()) && yv5.a(getBoundReceiver(), z29Var.getBoundReceiver());
        }
        if (obj instanceof m16) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        j16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
