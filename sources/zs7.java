// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zs7 {
    public long a;
    public long b;

    public static zs7 a(long j, long j2) {
        zs7 zs7Var = new zs7();
        zs7Var.a = j;
        zs7Var.b = j2;
        return zs7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zs7.class == obj.getClass()) {
            zs7 zs7Var = (zs7) obj;
            if (this.a == zs7Var.a && this.b == zs7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        return "TopicKey{dialogId=" + this.a + ", topicId=" + this.b + '}';
    }
}
