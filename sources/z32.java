// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z32 {
    public final int a;
    public final long b;

    public z32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static z32 a(Object obj) {
        if (obj instanceof gx2) {
            return new z32(2, ((gx2) obj).a);
        }
        if (obj instanceof k2d) {
            return new z32(1, ((k2d) obj).id);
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
        return Objects.hash(nu8.b(this.a), Long.valueOf(this.b));
    }
}
