// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w87 {
    public final uz5 a;
    public final int b;
    public final long c;

    public w87(List list, int i, long j) {
        this.a = uz5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w87)) {
            return false;
        }
        w87 w87Var = (w87) obj;
        return this.a.equals(w87Var.a) && this.b == w87Var.b && this.c == w87Var.c;
    }

    public final int hashCode() {
        return tef.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
