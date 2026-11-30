// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vj1 implements tj1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final c16 d;

    public vj1(long j, long j2, boolean z, c16 c16Var) {
        u0f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = c16Var;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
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
        int b = (((pxe.b(this.b) + ((pxe.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        c16 c16Var = this.d;
        return b + (c16Var != null ? c16Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : uv6.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        c16 c16Var = this.d;
        if (c16Var != null) {
            str = ", title=" + c16Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}
