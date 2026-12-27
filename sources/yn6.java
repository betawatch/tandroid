// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yn6 {
    public final long a;
    public final float b;
    public final long c;

    public yn6(xn6 xn6Var) {
        this.a = xn6Var.a;
        this.b = xn6Var.b;
        this.c = xn6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn6)) {
            return false;
        }
        yn6 yn6Var = (yn6) obj;
        return this.a == yn6Var.a && this.b == yn6Var.b && this.c == yn6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
