// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wk3 {
    public final zg9 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public wk3(zg9 zg9Var, int i, int i2) {
        w2h.a(zg9Var, "Null dependency anInterface.");
        this.a = zg9Var;
        this.b = i;
        this.c = i2;
    }

    public static wk3 a(zg9 zg9Var) {
        return new wk3(zg9Var, 1, 0);
    }

    public static wk3 b(Class cls) {
        return new wk3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wk3)) {
            return false;
        }
        wk3 wk3Var = (wk3) obj;
        return this.a.equals(wk3Var.a) && this.b == wk3Var.b && this.c == wk3Var.c;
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
                ns7.j(uwb.i(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return w50.k(sb, str, "}");
    }

    public wk3(int i, int i2, Class cls) {
        this(zg9.a(cls), i, i2);
    }
}
