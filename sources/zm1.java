// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zm1 implements xm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final ac6 d;

    public zm1(long j, long j2, boolean z, ac6 ac6Var) {
        alf.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = ac6Var;
    }

    @Override // ot7
    public final ix4 a() {
        return null;
    }

    @Override // ot7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zm1.class != obj.getClass()) {
            return false;
        }
        zm1 zm1Var = (zm1) obj;
        return this.a == zm1Var.a && this.b == zm1Var.b && this.c == zm1Var.c && Objects.equals(this.d, zm1Var.d);
    }

    public final int hashCode() {
        int b = (((ghf.b(this.b) + ((ghf.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        ac6 ac6Var = this.d;
        return b + (ac6Var != null ? ac6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : yz6.l(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        ac6 ac6Var = this.d;
        if (ac6Var != null) {
            str = ", title=" + ac6Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}
