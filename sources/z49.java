// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class z49 extends ib1 implements c46 {
    public final boolean a;

    public z49(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ib1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c46 getReflected() {
        if (this.a) {
            qwf.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        z36 compute = compute();
        if (compute != this) {
            return (c46) compute;
        }
        throw new tz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ib1
    public final z36 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z49) {
            z49 z49Var = (z49) obj;
            return getOwner().equals(z49Var.getOwner()) && getName().equals(z49Var.getName()) && getSignature().equals(z49Var.getSignature()) && uy5.a(getBoundReceiver(), z49Var.getBoundReceiver());
        }
        if (obj instanceof c46) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        z36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
