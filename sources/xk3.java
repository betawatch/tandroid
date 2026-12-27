// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xk3 {
    public final yh9 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public xk3(yh9 yh9Var, int i, int i2) {
        k4h.a(yh9Var, "Null dependency anInterface.");
        this.a = yh9Var;
        this.b = i;
        this.c = i2;
    }

    public static xk3 a(yh9 yh9Var) {
        return new xk3(yh9Var, 1, 0);
    }

    public static xk3 b(Class cls) {
        return new xk3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xk3)) {
            return false;
        }
        xk3 xk3Var = (xk3) obj;
        return this.a.equals(xk3Var.a) && this.b == xk3Var.b && this.c == xk3Var.c;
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
                bt7.j(ayb.i(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return w50.k(sb, str, "}");
    }

    public xk3(int i, int i2, Class cls) {
        this(yh9.a(cls), i, i2);
    }
}
