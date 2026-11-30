// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vj1 implements tj1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final zz5 d;

    public vj1(long j, long j2, boolean z, zz5 zz5Var) {
        yye.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = zz5Var;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vj1.class != obj.getClass()) {
            return false;
        }
        vj1 vj1Var = (vj1) obj;
        return this.a == vj1Var.a && this.b == vj1Var.b && this.c == vj1Var.c && Objects.equals(this.d, vj1Var.d);
    }

    public final int hashCode() {
        int b = (((qve.b(this.b) + ((qve.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        zz5 zz5Var = this.d;
        return b + (zz5Var != null ? zz5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : uv6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        zz5 zz5Var = this.d;
        if (zz5Var != null) {
            str = ", title=" + zz5Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}
