// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vc9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public vc9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final vc9 a(vc9 vc9Var, String str) {
        vc9 vc9Var2;
        long j;
        String c = b5i.c(str, this.c);
        if (vc9Var == null) {
            return null;
        }
        long j2 = vc9Var.b;
        if (!c.equals(b5i.c(str, vc9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            vc9Var2 = null;
            if (j4 + j3 == vc9Var.a) {
                return new vc9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            vc9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = vc9Var.a;
            if (j5 + j == this.a) {
                return new vc9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return vc9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vc9.class == obj.getClass()) {
            vc9 vc9Var = (vc9) obj;
            if (this.a == vc9Var.a && this.b == vc9Var.b && this.c.equals(vc9Var.c)) {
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
        return zt6.r(sb, this.b, ")");
    }
}
