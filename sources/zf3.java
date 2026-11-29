// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zf3 {
    public final z29 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public zf3(z29 z29Var, int i, int i2) {
        nze.a(z29Var, "Null dependency anInterface.");
        this.a = z29Var;
        this.b = i;
        this.c = i2;
    }

    public static zf3 a(z29 z29Var) {
        return new zf3(z29Var, 1, 0);
    }

    public static zf3 b(Class cls) {
        return new zf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zf3)) {
            return false;
        }
        zf3 zf3Var = (zf3) obj;
        return this.a.equals(zf3Var.a) && this.b == zf3Var.b && this.c == zf3Var.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        sb.append(b == 1 ? "required" : b == 0 ? "optional" : "set");
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 == 0) {
            str = "direct";
        } else if (b2 == 1) {
            str = "provider";
        } else {
            if (b2 != 2) {
                c17.c(mk9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return b10.k(sb, str, "}");
    }

    public zf3(int i, int i2, Class cls) {
        this(z29.a(cls), i, i2);
    }
}
