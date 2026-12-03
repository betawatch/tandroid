// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public w79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final w79 a(w79 w79Var, String str) {
        w79 w79Var2;
        long j;
        String c = z8f.c(str, this.c);
        if (w79Var == null) {
            return null;
        }
        long j2 = w79Var.b;
        if (!c.equals(z8f.c(str, w79Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            w79Var2 = null;
            if (j4 + j3 == w79Var.a) {
                return new w79(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            w79Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = w79Var.a;
            if (j5 + j == this.a) {
                return new w79(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return w79Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w79.class == obj.getClass()) {
            w79 w79Var = (w79) obj;
            if (this.a == w79Var.a && this.b == w79Var.b && this.c.equals(w79Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int hashCode = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        this.d = hashCode;
        return hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return my6.p(sb, this.b, ")");
    }
}
