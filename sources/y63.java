// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class y63 {
    public final c59 a;
    public final boolean b;

    public y63(c59 c59Var, boolean z) {
        this.a = c59Var;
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
