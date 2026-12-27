// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xc0 extends iz7 {
    public final hz7 a;
    public final gz7 b;

    public xc0(hz7 hz7Var, gz7 gz7Var) {
        this.a = hz7Var;
        this.b = gz7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iz7) {
            iz7 iz7Var = (iz7) obj;
            hz7 hz7Var = this.a;
            if (hz7Var != null ? hz7Var.equals(((xc0) iz7Var).a) : ((xc0) iz7Var).a == null) {
                gz7 gz7Var = this.b;
                xc0 xc0Var = (xc0) iz7Var;
                if (gz7Var != null ? gz7Var.equals(xc0Var.b) : xc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        hz7 hz7Var = this.a;
        int hashCode = ((hz7Var == null ? 0 : hz7Var.hashCode()) ^ 1000003) * 1000003;
        gz7 gz7Var = this.b;
        return hashCode ^ (gz7Var != null ? gz7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
