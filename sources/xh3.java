// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xh3 implements t68 {
    public final s68 a;
    public final long b;
    public final long c;
    public final pvb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public xh3(pvb pvbVar, long j, long j2, long j3, long j4, boolean z) {
        v2h.f(j >= 0 && j2 > j);
        this.d = pvbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new s68();
    }

    @Override // t68
    public final bga I() {
        if (this.f != 0) {
            return new wh3(this);
        }
        return null;
    }

    @Override // t68
    public final void Z0(long j) {
        this.n = ufe.k(j, 0L, this.f - 1);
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
    @Override // t68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long s(og3 og3Var) {
        long j;
        s68 s68Var;
        ?? r14;
        long j2;
        long j3;
        s68 s68Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        s68 s68Var3 = this.a;
        if (b == 0) {
            j = 0;
            s68Var = s68Var3;
            long j6 = og3Var.d;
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
                    s68Var2 = s68Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = og3Var.d;
                    if (s68Var3.b(og3Var, j9)) {
                        s68Var3.a(og3Var, false);
                        og3Var.f = 0;
                        long j11 = this.n;
                        long j12 = s68Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = s68Var3.d + s68Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = og3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                s68Var2 = s68Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                s68Var2 = s68Var3;
                                j4 = -1;
                                k = ufe.k((((j14 - j15) * j13) / (this.x - this.w)) + (og3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            s68Var2 = s68Var3;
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
                            av3.d("No ogg page can be found.");
                            return 0L;
                        }
                        s68Var2 = s68Var3;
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
                    ujd.a();
                    return 0L;
                }
                s68Var2 = s68Var3;
                j4 = -1;
                j3 = 2;
            }
            s68 s68Var4 = s68Var2;
            long j16 = j4;
            while (true) {
                s68Var4.b(og3Var, j16);
                s68Var4.a(og3Var, false);
                if (s68Var4.b > this.n) {
                    og3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                og3Var.j(s68Var4.d + s68Var4.e, false);
                this.r = og3Var.d;
                this.w = s68Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            s68Var = s68Var3;
            r14 = 0;
        }
        s68Var.a = r14;
        s68Var.b = j;
        s68Var.c = r14;
        s68Var.d = r14;
        s68Var.e = r14;
        if (!s68Var.b(og3Var, -1L)) {
            throw new EOFException();
        }
        s68Var.a(og3Var, r14);
        og3Var.j(s68Var.d + s68Var.e, r14);
        while (true) {
            j2 = s68Var.b;
            if ((s68Var.a & 4) == 4 || !s68Var.b(og3Var, -1L) || og3Var.d >= j5 || !s68Var.a(og3Var, true)) {
                break;
            }
            try {
                og3Var.j(s68Var.d + s68Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
