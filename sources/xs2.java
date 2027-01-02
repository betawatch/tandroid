// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xs2 extends ws2 implements vy9 {
    public final long i;
    public final long j;

    public xs2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // vy9
    public final long a() {
        return this.j;
    }

    @Override // vy9
    public final long b() {
        return this.b;
    }

    @Override // vy9
    public final long c(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // ws2, qy9
    public final py9 f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                sy9 sy9Var = new sy9(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new py9(sy9Var, sy9Var);
            }
        }
        return super.f(j);
    }

    @Override // vy9
    public final int g() {
        return this.e;
    }

    @Override // ws2, qy9
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
