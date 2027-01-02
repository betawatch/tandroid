// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z39 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public z39(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final z39 a(z39 z39Var, String str) {
        z39 z39Var2;
        long j;
        String c = yei.c(str, this.c);
        if (z39Var == null) {
            return null;
        }
        long j2 = z39Var.b;
        if (!c.equals(yei.c(str, z39Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            z39Var2 = null;
            if (j4 + j3 == z39Var.a) {
                return new z39(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            z39Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = z39Var.a;
            if (j5 + j == this.a) {
                return new z39(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return z39Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z39.class == obj.getClass()) {
            z39 z39Var = (z39) obj;
            if (this.a == z39Var.a && this.b == z39Var.b && this.c.equals(z39Var.c)) {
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
        return tm6.s(sb, this.b, ")");
    }
}
