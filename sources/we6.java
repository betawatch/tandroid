// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class we6 {
    public final long a;
    public final float b;
    public final long c;

    public we6(ve6 ve6Var) {
        this.a = ve6Var.a;
        this.b = ve6Var.b;
        this.c = ve6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof we6)) {
            return false;
        }
        we6 we6Var = (we6) obj;
        return this.a == we6Var.a && this.b == we6Var.b && this.c == we6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
