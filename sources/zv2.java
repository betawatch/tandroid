// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class zv2 implements a8a {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public zv2(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = ((Math.max(0L, j3) << 3) * 1000000) / i;
        }
    }

    @Override // a8a
    public final boolean d() {
        return this.d != -1 || this.g;
    }

    @Override // a8a
    public final boolean e() {
        return this.h;
    }

    @Override // a8a
    public z7a f(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            c8a c8aVar = new c8a(0L, j3);
            return new z7a(c8aVar, c8aVar);
        }
        int i = this.e;
        long j4 = this.c;
        long j5 = (((i * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            j5 = Math.min(j5, j2 - j4);
        }
        long max = Math.max(j5, 0L) + j3;
        long max2 = ((Math.max(0L, max - j3) << 3) * 1000000) / i;
        c8a c8aVar2 = new c8a(max2, max);
        if (j2 != -1 && max2 < j) {
            long j6 = max + j4;
            if (j6 < this.a) {
                return new z7a(c8aVar2, new c8a(((Math.max(0L, j6 - j3) << 3) * 1000000) / i, j6));
            }
        }
        return new z7a(c8aVar2, c8aVar2);
    }

    @Override // a8a
    public long h() {
        return this.f;
    }
}
