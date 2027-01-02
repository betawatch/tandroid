// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yi7 implements rg7 {
    public final long a;
    public final long b;
    public final long c;

    public yi7(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi7)) {
            return false;
        }
        yi7 yi7Var = (yi7) obj;
        return this.a == yi7Var.a && this.b == yi7Var.b && this.c == yi7Var.c;
    }

    public final int hashCode() {
        return vd4.h(this.c) + ((vd4.h(this.b) + ((vd4.h(this.a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public yi7(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
