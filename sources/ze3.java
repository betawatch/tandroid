// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ze3 {
    public final q29 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public ze3(q29 q29Var, int i, int i2) {
        bze.a(q29Var, "Null dependency anInterface.");
        this.a = q29Var;
        this.b = i;
        this.c = i2;
    }

    public static ze3 a(q29 q29Var) {
        return new ze3(q29Var, 1, 0);
    }

    public static ze3 b(Class cls) {
        return new ze3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ze3)) {
            return false;
        }
        ze3 ze3Var = (ze3) obj;
        return this.a.equals(ze3Var.a) && this.b == ze3Var.b && this.c == ze3Var.c;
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
                l07.e(ck9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return b00.k(sb, str, "}");
    }

    public ze3(int i, int i2, Class cls) {
        this(q29.a(cls), i, i2);
    }
}
