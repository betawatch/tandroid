// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y32 {
    public final int a;
    public final long b;

    public y32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static y32 a(Object obj) {
        if (obj instanceof ex2) {
            return new y32(2, ((ex2) obj).a);
        }
        if (obj instanceof qzc) {
            return new y32(1, ((qzc) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y32.class != obj.getClass()) {
            return false;
        }
        y32 y32Var = (y32) obj;
        return this.b == y32Var.b && this.a == y32Var.a;
    }

    public final int hashCode() {
        return Objects.hash(vs8.b(this.a), Long.valueOf(this.b));
    }
}
