// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w22 {
    public final int a;
    public final long b;

    public w22(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static w22 a(Object obj) {
        if (obj instanceof rv2) {
            return new w22(2, ((rv2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new w22(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w22.class != obj.getClass()) {
            return false;
        }
        w22 w22Var = (w22) obj;
        return this.b == w22Var.b && this.a == w22Var.a;
    }

    public final int hashCode() {
        return Objects.hash(km8.b(this.a), Long.valueOf(this.b));
    }
}
