// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zc0 extends xy7 {
    public final wy7 a;
    public final vy7 b;

    public zc0(wy7 wy7Var, vy7 vy7Var) {
        this.a = wy7Var;
        this.b = vy7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xy7) {
            xy7 xy7Var = (xy7) obj;
            wy7 wy7Var = this.a;
            if (wy7Var != null ? wy7Var.equals(((zc0) xy7Var).a) : ((zc0) xy7Var).a == null) {
                vy7 vy7Var = this.b;
                zc0 zc0Var = (zc0) xy7Var;
                if (vy7Var != null ? vy7Var.equals(zc0Var.b) : zc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        wy7 wy7Var = this.a;
        int hashCode = ((wy7Var == null ? 0 : wy7Var.hashCode()) ^ 1000003) * 1000003;
        vy7 vy7Var = this.b;
        return hashCode ^ (vy7Var != null ? vy7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
