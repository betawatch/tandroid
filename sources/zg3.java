// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zg3 {
    public final i89 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public zg3(i89 i89Var, int i, int i2) {
        h5f.a(i89Var, "Null dependency anInterface.");
        this.a = i89Var;
        this.b = i;
        this.c = i2;
    }

    public static zg3 a(i89 i89Var) {
        return new zg3(i89Var, 1, 0);
    }

    public static zg3 b(Class cls) {
        return new zg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zg3)) {
            return false;
        }
        zg3 zg3Var = (zg3) obj;
        return this.a.equals(zg3Var.a) && this.b == zg3Var.b && this.c == zg3Var.c;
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
                k47.b(gp9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return j10.k(sb, str, "}");
    }

    public zg3(int i, int i2, Class cls) {
        this(i89.a(cls), i, i2);
    }
}
