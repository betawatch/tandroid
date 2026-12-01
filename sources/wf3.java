// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wf3 {
    public final a59 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public wf3(a59 a59Var, int i, int i2) {
        y1f.a(a59Var, "Null dependency anInterface.");
        this.a = a59Var;
        this.b = i;
        this.c = i2;
    }

    public static wf3 a(a59 a59Var) {
        return new wf3(a59Var, 1, 0);
    }

    public static wf3 b(Class cls) {
        return new wf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wf3)) {
            return false;
        }
        wf3 wf3Var = (wf3) obj;
        return this.a.equals(wf3Var.a) && this.b == wf3Var.b && this.c == wf3Var.c;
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
                i27.c(mm9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return m00.k(sb, str, "}");
    }

    public wf3(int i, int i2, Class cls) {
        this(a59.a(cls), i, i2);
    }
}
