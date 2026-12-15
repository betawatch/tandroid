// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vl7 {
    public long a;
    public long b;

    public static vl7 a(long j, long j2) {
        vl7 vl7Var = new vl7();
        vl7Var.a = j;
        vl7Var.b = j2;
        return vl7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vl7.class == obj.getClass()) {
            vl7 vl7Var = (vl7) obj;
            if (this.a == vl7Var.a && this.b == vl7Var.b) {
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
