// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v52 {
    public final int a;
    public final long b;

    public v52(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static v52 a(Object obj) {
        if (obj instanceof xz2) {
            return new v52(2, ((xz2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new v52(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v52.class != obj.getClass()) {
            return false;
        }
        v52 v52Var = (v52) obj;
        return this.b == v52Var.b && this.a == v52Var.a;
    }

    public final int hashCode() {
        return Objects.hash(g09.b(this.a), Long.valueOf(this.b));
    }
}
