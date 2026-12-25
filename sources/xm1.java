// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xm1 implements vm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final xb6 d;

    public xm1(long j, long j2, boolean z, xb6 xb6Var) {
        tjf.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = xb6Var;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xm1.class != obj.getClass()) {
            return false;
        }
        xm1 xm1Var = (xm1) obj;
        return this.a == xm1Var.a && this.b == xm1Var.b && this.c == xm1Var.c && Objects.equals(this.d, xm1Var.d);
    }

    public final int hashCode() {
        int b = (((bgf.b(this.b) + ((bgf.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        xb6 xb6Var = this.d;
        return b + (xb6Var != null ? xb6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : jz6.m(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        xb6 xb6Var = this.d;
        if (xb6Var != null) {
            str = ", title=" + xb6Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
