// default package

import java.io.EOFException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xc3 implements ou7 {
    public final nu7 a;
    public final long b;
    public final long c;
    public final sgb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public xc3(sgb sgbVar, long j, long j2, long j3, long j4, boolean z) {
        u0f.f(j >= 0 && j2 > j);
        this.d = sgbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new nu7();
    }

    @Override // ou7
    public final r2a D() {
        if (this.f != 0) {
            return new wc3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // ou7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long p(ob3 ob3Var) {
        long j;
        nu7 nu7Var;
        ?? r14;
        long j2;
        long j3;
        nu7 nu7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        nu7 nu7Var3 = this.a;
        if (b == 0) {
            j = 0;
            nu7Var = nu7Var3;
            long j7 = ob3Var.d;
            this.h = j7;
            this.e = (byte) 1;
            long j8 = j6 - 65307;
            if (j8 > j7) {
                return j8;
            }
            r14 = 0;
        } else if (b != 1) {
            if (b == 2) {
                long j9 = this.r;
                long j10 = this.s;
                if (j9 == j10) {
                    nu7Var2 = nu7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = ob3Var.d;
                    if (nu7Var3.b(ob3Var, j10)) {
                        nu7Var3.a(ob3Var, false);
                        ob3Var.f = 0;
                        long j12 = this.n;
                        long j13 = nu7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = nu7Var3.d + nu7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = ob3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                nu7Var2 = nu7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                nu7Var2 = nu7Var3;
                                j4 = -1;
                                j5 = egc.j((((j15 - j16) * j14) / (this.x - this.w)) + (ob3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            nu7Var2 = nu7Var3;
                            j5 = -1;
                            j4 = -1;
                        }
                        if (j5 == j4) {
                            return j5;
                        }
                        this.e = (byte) 3;
                    } else {
                        j5 = this.r;
                        if (j5 == j11) {
                            js3.e("No ogg page can be found.");
                            return 0L;
                        }
                        nu7Var2 = nu7Var3;
                        j4 = -1;
                    }
                }
                j3 = 2;
                if (j5 == j4) {
                }
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    llb.c();
                    return 0L;
                }
                nu7Var2 = nu7Var3;
                j4 = -1;
                j3 = 2;
            }
            nu7 nu7Var4 = nu7Var2;
            long j17 = j4;
            while (true) {
                nu7Var4.b(ob3Var, j17);
                nu7Var4.a(ob3Var, false);
                if (nu7Var4.b > this.n) {
                    ob3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                ob3Var.m(nu7Var4.d + nu7Var4.e, false);
                this.r = ob3Var.d;
                this.w = nu7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            nu7Var = nu7Var3;
            r14 = 0;
        }
        nu7Var.a = r14;
        nu7Var.b = j;
        nu7Var.c = r14;
        nu7Var.d = r14;
        nu7Var.e = r14;
        if (!nu7Var.b(ob3Var, -1L)) {
            throw new EOFException();
        }
        nu7Var.a(ob3Var, r14);
        ob3Var.m(nu7Var.d + nu7Var.e, r14);
        while (true) {
            j2 = nu7Var.b;
            if ((nu7Var.a & 4) == 4 || !nu7Var.b(ob3Var, -1L) || ob3Var.d >= j6 || !nu7Var.a(ob3Var, true)) {
                break;
            }
            try {
                ob3Var.m(nu7Var.d + nu7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // ou7
    public final void p0(long j) {
        this.n = egc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
