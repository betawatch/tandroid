// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xc0 extends uy7 {
    public final ty7 a;
    public final sy7 b;

    public xc0(ty7 ty7Var, sy7 sy7Var) {
        this.a = ty7Var;
        this.b = sy7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uy7) {
            uy7 uy7Var = (uy7) obj;
            ty7 ty7Var = this.a;
            if (ty7Var != null ? ty7Var.equals(((xc0) uy7Var).a) : ((xc0) uy7Var).a == null) {
                sy7 sy7Var = this.b;
                xc0 xc0Var = (xc0) uy7Var;
                if (sy7Var != null ? sy7Var.equals(xc0Var.b) : xc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ty7 ty7Var = this.a;
        int hashCode = ((ty7Var == null ? 0 : ty7Var.hashCode()) ^ 1000003) * 1000003;
        sy7 sy7Var = this.b;
        return hashCode ^ (sy7Var != null ? sy7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
