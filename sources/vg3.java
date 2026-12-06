// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vg3 {
    public final l79 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public vg3(l79 l79Var, int i, int i2) {
        v4f.a(l79Var, "Null dependency anInterface.");
        this.a = l79Var;
        this.b = i;
        this.c = i2;
    }

    public static vg3 a(l79 l79Var) {
        return new vg3(l79Var, 1, 0);
    }

    public static vg3 b(Class cls) {
        return new vg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vg3)) {
            return false;
        }
        vg3 vg3Var = (vg3) obj;
        return this.a.equals(vg3Var.a) && this.b == vg3Var.b && this.c == vg3Var.c;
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
                s37.b(to9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return f10.k(sb, str, "}");
    }

    public vg3(int i, int i2, Class cls) {
        this(l79.a(cls), i, i2);
    }
}
