// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wc6 {
    public final long a;
    public final float b;
    public final long c;

    public wc6(vc6 vc6Var) {
        this.a = vc6Var.a;
        this.b = vc6Var.b;
        this.c = vc6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc6)) {
            return false;
        }
        wc6 wc6Var = (wc6) obj;
        return this.a == wc6Var.a && this.b == wc6Var.b && this.c == wc6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
