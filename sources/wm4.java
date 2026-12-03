// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wm4 implements ea4 {
    public ga4 f;
    public u7c g;
    public zj7 i;
    public ym4 j;
    public int k;
    public int l;
    public vm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final c38 b = new c38(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final t21 e = new t21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        ym4 ym4Var;
        int i;
        j4a nd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((bd3) fa4Var).f = 0;
            bd3 bd3Var = (bd3) fa4Var;
            long e = bd3Var.e();
            zj7 a = nse.a(bd3Var, z3, z2);
            bd3Var.l((int) (bd3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((bd3) fa4Var).d(bArr, 0, bArr.length, false);
            ((bd3) fa4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            c38 c38Var = new c38(4);
            ((bd3) fa4Var).c(c38Var.a, 0, 4, false);
            if (c38Var.C() != 1716281667) {
                throw f38.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            ym4 ym4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((bd3) fa4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ze1 ze1Var = new ze1(i2, bArr2);
                bd3 bd3Var2 = (bd3) fa4Var;
                bd3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = ze1Var.e();
                int f = ze1Var.f(r10);
                int f2 = ze1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    bd3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    ym4Var2 = new ym4(i2, bArr3);
                } else {
                    if (ym4Var2 == null) {
                        yf8.d();
                        return z4 ? 1 : 0;
                    }
                    zj7 zj7Var = ym4Var2.l;
                    if (f == i3) {
                        c38 c38Var2 = new c38(f2);
                        bd3Var2.c(c38Var2.a, z4 ? 1 : 0, f2, z4);
                        ym4Var2 = new ym4(ym4Var2.a, ym4Var2.b, ym4Var2.c, ym4Var2.d, ym4Var2.e, ym4Var2.g, ym4Var2.h, ym4Var2.j, nse.b(c38Var2), ym4Var2.l);
                    } else {
                        if (f == i2) {
                            c38 c38Var3 = new c38(f2);
                            bd3Var2.c(c38Var3.a, 0, f2, false);
                            c38Var3.O(i2);
                            zj7 a2 = puc.a(Arrays.asList((String[]) o9f.b(c38Var3, false, false).b));
                            if (zj7Var != null) {
                                a2 = zj7Var.b(a2);
                            }
                            ym4Var = new ym4(ym4Var2.a, ym4Var2.b, ym4Var2.c, ym4Var2.d, ym4Var2.e, ym4Var2.g, ym4Var2.h, ym4Var2.j, ym4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                bd3Var2.l(f2, false);
                            } else if (z2) {
                                bd3Var2.l(f2, false);
                            } else {
                                c38 c38Var4 = new c38(f2);
                                bd3Var2.c(c38Var4.a, 0, f2, false);
                                c38Var4.O(4);
                                zj7 zj7Var2 = new zj7(is5.u(ti8.d(c38Var4)));
                                if (zj7Var != null) {
                                    zj7Var2 = zj7Var.b(zj7Var2);
                                }
                                ym4Var = new ym4(ym4Var2.a, ym4Var2.b, ym4Var2.c, ym4Var2.d, ym4Var2.e, ym4Var2.g, ym4Var2.h, ym4Var2.j, ym4Var2.k, zj7Var2);
                            }
                        }
                        ym4Var2 = ym4Var;
                    }
                    z4 = false;
                }
                String str = gic.a;
                this.j = ym4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            cr4 c = this.j.c(bArr, this.i);
            u7c u7cVar = this.g;
            String str2 = gic.a;
            br4 a3 = c.a();
            a3.r = ik7.n("audio/flac");
            ttb.v(a3, u7cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((bd3) fa4Var).f = 0;
            c38 c38Var5 = new c38(2);
            bd3 bd3Var3 = (bd3) fa4Var;
            bd3Var3.d(c38Var5.a, 0, 2, false);
            int H = c38Var5.H();
            if ((H >> 2) != 16382) {
                bd3Var3.f = 0;
                throw f38.a("First frame does not start with sync code.", null);
            }
            bd3Var3.f = 0;
            this.l = H;
            ga4 ga4Var = this.f;
            String str3 = gic.a;
            long j5 = bd3Var3.d;
            long j6 = bd3Var3.c;
            this.j.getClass();
            ym4 ym4Var3 = this.j;
            m17 m17Var = ym4Var3.k;
            if (m17Var != null && ((long[]) m17Var.b).length > 0) {
                nd0Var = new nd0(ym4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || ym4Var3.j <= 0) {
                i = 0;
                nd0Var = new nd0(ym4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = ym4Var3.c;
                iw3 iw3Var = new iw3(ym4Var3, (byte) 22);
                wp wpVar = new wp(ym4Var3, i5);
                long b2 = ym4Var3.b();
                long j7 = ym4Var3.j;
                int i7 = ym4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = ym4Var3.a;
                    j = 64 + (((((i8 != ym4Var3.b || i8 <= 0) ? 4096L : i8) * ym4Var3.g) * ym4Var3.h) / 8);
                }
                vm4 vm4Var = new vm4(iw3Var, wpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = vm4Var;
                nd0Var = vm4Var.a;
            }
            ga4Var.m0(nd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            jnb.c();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        vm4 vm4Var2 = this.m;
        if (vm4Var2 != null && vm4Var2.c != null) {
            return vm4Var2.a((bd3) fa4Var, t21Var);
        }
        if (this.o == -1) {
            ym4 ym4Var4 = this.j;
            ((bd3) fa4Var).f = 0;
            bd3 bd3Var4 = (bd3) fa4Var;
            bd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            bd3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            bd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            c38 c38Var6 = new c38(r10);
            byte[] bArr5 = c38Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int i10 = bd3Var4.i(i9, r10 - i9, bArr5);
                if (i10 == -1) {
                    break;
                }
                i9 += i10;
            }
            c38Var6.M(i9);
            bd3Var4.f = 0;
            try {
                I = c38Var6.I();
                if (objArr == false) {
                    I *= ym4Var4.b;
                }
                j3 = ym4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw f38.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            c38 c38Var7 = this.b;
            int i11 = c38Var7.c;
            if (i11 < 32768) {
                int read = ((bd3) fa4Var).read(c38Var7.a, i11, 32768 - i11);
                r3 = read == -1;
                if (!r3) {
                    c38Var7.M(i11 + read);
                } else if (c38Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    ym4 ym4Var5 = this.j;
                    String str4 = gic.a;
                    this.g.a(j8 / ym4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i12 = c38Var7.b;
            int i13 = this.n;
            int i14 = this.k;
            if (i13 < i14) {
                c38Var7.O(Math.min(i14 - i13, c38Var7.a()));
            }
            this.j.getClass();
            int i15 = c38Var7.b;
            while (true) {
                int i16 = c38Var7.c - 16;
                t21 t21Var2 = this.e;
                if (i15 <= i16) {
                    c38Var7.N(i15);
                    if (jse.a(c38Var7, this.j, this.l, t21Var2)) {
                        c38Var7.N(i15);
                        j2 = t21Var2.a;
                        break;
                    }
                    i15++;
                } else {
                    if (r3) {
                        while (true) {
                            int i17 = c38Var7.c;
                            if (i15 > i17 - this.k) {
                                c38Var7.N(i17);
                                break;
                            }
                            c38Var7.N(i15);
                            try {
                                z = jse.a(c38Var7, this.j, this.l, t21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (c38Var7.b > c38Var7.c) {
                                z = false;
                            }
                            if (z) {
                                c38Var7.N(i15);
                                j2 = t21Var2.a;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        c38Var7.N(i15);
                    }
                    j2 = -1;
                }
            }
            int i18 = c38Var7.b - i12;
            c38Var7.N(i12);
            this.g.e(i18, c38Var7);
            int i19 = this.n + i18;
            this.n = i19;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                ym4 ym4Var6 = this.j;
                String str5 = gic.a;
                this.g.a(j9 / ym4Var6.e, 1, i19, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = c38Var7.a.length - c38Var7.c;
            if (c38Var7.a() < 16 && length < 16) {
                int a4 = c38Var7.a();
                byte[] bArr6 = c38Var7.a;
                System.arraycopy(bArr6, c38Var7.b, bArr6, 0, a4);
                c38Var7.N(0);
                c38Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        nse.a(bd3Var, false, false);
        c38 c38Var = new c38(4);
        bd3Var.d(c38Var.a, 0, 4, false);
        return c38Var.C() == 1716281667;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            vm4 vm4Var = this.m;
            if (vm4Var != null) {
                vm4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        this.g = ga4Var.e0(0, 1);
        ga4Var.B();
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
