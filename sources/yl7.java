// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yl7 {
    public long a;
    public long b;

    public static yl7 a(long j, long j2) {
        yl7 yl7Var = new yl7();
        yl7Var.a = j;
        yl7Var.b = j2;
        return yl7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yl7.class == obj.getClass()) {
            yl7 yl7Var = (yl7) obj;
            if (this.a == yl7Var.a && this.b == yl7Var.b) {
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
