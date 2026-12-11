// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yk7 {
    public long a;
    public long b;

    public static yk7 a(long j, long j2) {
        yk7 yk7Var = new yk7();
        yk7Var.a = j;
        yk7Var.b = j2;
        return yk7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yk7.class == obj.getClass()) {
            yk7 yk7Var = (yk7) obj;
            if (this.a == yk7Var.a && this.b == yk7Var.b) {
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
