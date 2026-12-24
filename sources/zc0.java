// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zc0 extends lz7 {
    public final kz7 a;
    public final jz7 b;

    public zc0(kz7 kz7Var, jz7 jz7Var) {
        this.a = kz7Var;
        this.b = jz7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lz7) {
            lz7 lz7Var = (lz7) obj;
            kz7 kz7Var = this.a;
            if (kz7Var != null ? kz7Var.equals(((zc0) lz7Var).a) : ((zc0) lz7Var).a == null) {
                jz7 jz7Var = this.b;
                zc0 zc0Var = (zc0) lz7Var;
                if (jz7Var != null ? jz7Var.equals(zc0Var.b) : zc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        kz7 kz7Var = this.a;
        int hashCode = ((kz7Var == null ? 0 : kz7Var.hashCode()) ^ 1000003) * 1000003;
        jz7 jz7Var = this.b;
        return hashCode ^ (jz7Var != null ? jz7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
