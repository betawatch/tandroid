// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y63 {
    public final a59 a;
    public final boolean b;

    public y63(a59 a59Var, boolean z) {
        this.a = a59Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y63) {
            y63 y63Var = (y63) obj;
            if (y63Var.a.equals(this.a) && y63Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
