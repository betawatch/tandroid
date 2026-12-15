// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wa0 extends q23 {
    public final String a;

    public wa0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q23)) {
            return false;
        }
        return this.a.equals(((wa0) ((q23) obj)).a);
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return o40.l(new StringBuilder("User{identifier="), this.a, "}");
    }
}
