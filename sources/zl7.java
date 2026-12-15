// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zl7 {
    public long a;
    public long b;

    public static zl7 a(long j, long j2) {
        zl7 zl7Var = new zl7();
        zl7Var.a = j;
        zl7Var.b = j2;
        return zl7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zl7.class == obj.getClass()) {
            zl7 zl7Var = (zl7) obj;
            if (this.a == zl7Var.a && this.b == zl7Var.b) {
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
