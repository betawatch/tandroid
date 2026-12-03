// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class vk1 implements tk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final v26 d;

    public vk1(long j, long j2, boolean z, v26 v26Var) {
        v2f.f(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = v26Var;
    }

    @Override // yj7
    public final er4 a() {
        return null;
    }

    @Override // yj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vk1.class != obj.getClass()) {
            return false;
        }
        vk1 vk1Var = (vk1) obj;
        return this.a == vk1Var.a && this.b == vk1Var.b && this.c == vk1Var.c && Objects.equals(this.d, vk1Var.d);
    }

    public final int hashCode() {
        int b = (((qze.b(this.b) + ((qze.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        v26 v26Var = this.d;
        return b + (v26Var != null ? v26Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : x07.n(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        v26 v26Var = this.d;
        if (v26Var != null) {
            str = ", title=" + v26Var;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // yj7
    public final void b(jx6 jx6Var) {
    }
}
