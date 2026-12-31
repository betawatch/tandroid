// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vi7 {
    public long a;
    public long b;

    public static vi7 a(long j, long j2) {
        vi7 vi7Var = new vi7();
        vi7Var.a = j;
        vi7Var.b = j2;
        return vi7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vi7.class == obj.getClass()) {
            vi7 vi7Var = (vi7) obj;
            if (this.a == vi7Var.a && this.b == vi7Var.b) {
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
