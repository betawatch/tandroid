// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w52 {
    public final int a;
    public final long b;

    public w52(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static w52 a(Object obj) {
        if (obj instanceof yz2) {
            return new w52(2, ((yz2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new w52(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w52.class != obj.getClass()) {
            return false;
        }
        w52 w52Var = (w52) obj;
        return this.b == w52Var.b && this.a == w52Var.a;
    }

    public final int hashCode() {
        return Objects.hash(g19.b(this.a), Long.valueOf(this.b));
    }
}
