// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wl7 {
    public long a;
    public long b;

    public static wl7 a(long j, long j2) {
        wl7 wl7Var = new wl7();
        wl7Var.a = j;
        wl7Var.b = j2;
        return wl7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wl7.class == obj.getClass()) {
            wl7 wl7Var = (wl7) obj;
            if (this.a == wl7Var.a && this.b == wl7Var.b) {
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
