// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class x79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public x79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final x79 a(x79 x79Var, String str) {
        x79 x79Var2;
        long j;
        String c = z8f.c(str, this.c);
        if (x79Var == null) {
            return null;
        }
        long j2 = x79Var.b;
        if (!c.equals(z8f.c(str, x79Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            x79Var2 = null;
            if (j4 + j3 == x79Var.a) {
                return new x79(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            x79Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = x79Var.a;
            if (j5 + j == this.a) {
                return new x79(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return x79Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x79.class == obj.getClass()) {
            x79 x79Var = (x79) obj;
            if (this.a == x79Var.a && this.b == x79Var.b && this.c.equals(x79Var.c)) {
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
        return x07.p(sb, this.b, ")");
    }
}
