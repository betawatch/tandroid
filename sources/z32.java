// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z32 {
    public final int a;
    public final long b;

    public z32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static z32 a(Object obj) {
        if (obj instanceof fx2) {
            return new z32(2, ((fx2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new z32(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z32.class != obj.getClass()) {
            return false;
        }
        z32 z32Var = (z32) obj;
        return this.b == z32Var.b && this.a == z32Var.a;
    }

    public final int hashCode() {
        return Objects.hash(np8.b(this.a), Long.valueOf(this.b));
    }
}
