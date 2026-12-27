// default package

import java.io.EOFException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yh3 implements q78 {
    public final p78 a;
    public final long b;
    public final long c;
    public final nwb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public yh3(nwb nwbVar, long j, long j2, long j3, long j4, boolean z) {
        i4h.f(j >= 0 && j2 > j);
        this.d = nwbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new p78();
    }

    @Override // q78
    public final aha I() {
        if (this.f != 0) {
            return new xh3(this);
        }
        return null;
    }

    @Override // q78
    public final void a1(long j) {
        this.n = ghe.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // q78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long s(pg3 pg3Var) {
        long j;
        p78 p78Var;
        ?? r14;
        long j2;
        long j3;
        p78 p78Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        p78 p78Var3 = this.a;
        if (b == 0) {
            j = 0;
            p78Var = p78Var3;
            long j6 = pg3Var.d;
            this.h = j6;
            this.e = (byte) 1;
            long j7 = j5 - 65307;
            if (j7 > j6) {
                return j7;
            }
            r14 = 0;
        } else if (b != 1) {
            if (b == 2) {
                long j8 = this.r;
                long j9 = this.s;
                if (j8 == j9) {
                    p78Var2 = p78Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = pg3Var.d;
                    if (p78Var3.b(pg3Var, j9)) {
                        p78Var3.a(pg3Var, false);
                        pg3Var.f = 0;
                        long j11 = this.n;
                        long j12 = p78Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = p78Var3.d + p78Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = pg3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                p78Var2 = p78Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                p78Var2 = p78Var3;
                                j4 = -1;
                                k = ghe.k((((j14 - j15) * j13) / (this.x - this.w)) + (pg3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            p78Var2 = p78Var3;
                            k = -1;
                            j4 = -1;
                        }
                        if (k == j4) {
                            return k;
                        }
                        this.e = (byte) 3;
                    } else {
                        k = this.r;
                        if (k == j10) {
                            po6.o("No ogg page can be found.");
                            return 0L;
                        }
                        p78Var2 = p78Var3;
                        j4 = -1;
                    }
                }
                j3 = 2;
                if (k == j4) {
                }
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    dld.a();
                    return 0L;
                }
                p78Var2 = p78Var3;
                j4 = -1;
                j3 = 2;
            }
            p78 p78Var4 = p78Var2;
            long j16 = j4;
            while (true) {
                p78Var4.b(pg3Var, j16);
                p78Var4.a(pg3Var, false);
                if (p78Var4.b > this.n) {
                    pg3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                pg3Var.j(p78Var4.d + p78Var4.e, false);
                this.r = pg3Var.d;
                this.w = p78Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            p78Var = p78Var3;
            r14 = 0;
        }
        p78Var.a = r14;
        p78Var.b = j;
        p78Var.c = r14;
        p78Var.d = r14;
        p78Var.e = r14;
        if (!p78Var.b(pg3Var, -1L)) {
            throw new EOFException();
        }
        p78Var.a(pg3Var, r14);
        pg3Var.j(p78Var.d + p78Var.e, r14);
        while (true) {
            j2 = p78Var.b;
            if ((p78Var.a & 4) == 4 || !p78Var.b(pg3Var, -1L) || pg3Var.d >= j5 || !p78Var.a(pg3Var, true)) {
                break;
            }
            try {
                pg3Var.j(p78Var.d + p78Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
