// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vy6 {
    public final kq5 a;
    public final int b;
    public final long c;

    public vy6(List list, int i, long j) {
        this.a = kq5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy6)) {
            return false;
        }
        vy6 vy6Var = (vy6) obj;
        return this.a.equals(vy6Var.a) && this.b == vy6Var.b && this.c == vy6Var.c;
    }

    public final int hashCode() {
        return dwe.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
