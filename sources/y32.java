// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y32 {
    public final int a;
    public final long b;

    public y32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static y32 a(Object obj) {
        if (obj instanceof vx2) {
            return new y32(2, ((vx2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new y32(1, ((TLRPC.User) obj).id);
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
        return Objects.hash(vu8.b(this.a), Long.valueOf(this.b));
    }
}
