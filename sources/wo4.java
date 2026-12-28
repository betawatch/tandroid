// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wo4 implements wb4 {
    public yb4 f;
    public axe g;
    public jm7 i;
    public yo4 j;
    public int k;
    public int l;
    public vo4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final z68 b = new z68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final o31 e = new o31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        yo4 yo4Var;
        int i;
        f7a pe0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((sd3) xb4Var).f = 0;
            sd3 sd3Var = (sd3) xb4Var;
            long l = sd3Var.l();
            jm7 a = clh.a(sd3Var, z3, z2);
            sd3Var.h((int) (sd3Var.l() - l), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((sd3) xb4Var).i(bArr, 0, bArr.length, false);
            ((sd3) xb4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            z68 z68Var = new z68(4);
            ((sd3) xb4Var).g(z68Var.a, 0, 4, false);
            if (z68Var.C() != 1716281667) {
                throw c78.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            yo4 yo4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((sd3) xb4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                of1 of1Var = new of1(i2, bArr2);
                sd3 sd3Var2 = (sd3) xb4Var;
                sd3Var2.i(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = of1Var.e();
                int f = of1Var.f(r10);
                int f2 = of1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    sd3Var2.g(bArr3, z4 ? 1 : 0, 38, z4);
                    yo4Var2 = new yo4(i2, bArr3);
                } else {
                    if (yo4Var2 == null) {
                        q78.d();
                        return z4 ? 1 : 0;
                    }
                    jm7 jm7Var = yo4Var2.l;
                    if (f == i3) {
                        z68 z68Var2 = new z68(f2);
                        sd3Var2.g(z68Var2.a, z4 ? 1 : 0, f2, z4);
                        yo4Var2 = new yo4(yo4Var2.a, yo4Var2.b, yo4Var2.c, yo4Var2.d, yo4Var2.e, yo4Var2.g, yo4Var2.h, yo4Var2.j, clh.b(z68Var2), yo4Var2.l);
                    } else {
                        if (f == i2) {
                            z68 z68Var3 = new z68(f2);
                            sd3Var2.g(z68Var3.a, 0, f2, false);
                            z68Var3.O(i2);
                            jm7 a2 = slf.a(Arrays.asList(j2i.b(z68Var3, false, false).a));
                            if (jm7Var != null) {
                                a2 = jm7Var.b(a2);
                            }
                            yo4Var = new yo4(yo4Var2.a, yo4Var2.b, yo4Var2.c, yo4Var2.d, yo4Var2.e, yo4Var2.g, yo4Var2.h, yo4Var2.j, yo4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                sd3Var2.h(f2, false);
                            } else if (z2) {
                                sd3Var2.h(f2, false);
                            } else {
                                z68 z68Var4 = new z68(f2);
                                sd3Var2.g(z68Var4.a, 0, f2, false);
                                z68Var4.O(4);
                                jm7 jm7Var2 = new jm7(dv5.u(bm8.d(z68Var4)));
                                if (jm7Var != null) {
                                    jm7Var2 = jm7Var.b(jm7Var2);
                                }
                                yo4Var = new yo4(yo4Var2.a, yo4Var2.b, yo4Var2.c, yo4Var2.d, yo4Var2.e, yo4Var2.g, yo4Var2.h, yo4Var2.j, yo4Var2.k, jm7Var2);
                            }
                        }
                        yo4Var2 = yo4Var;
                    }
                    z4 = false;
                }
                String str = t7f.a;
                this.j = yo4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            dt4 c = this.j.c(bArr, this.i);
            axe axeVar = this.g;
            String str2 = t7f.a;
            ct4 a3 = c.a();
            a3.r = sm7.n("audio/flac");
            emb.u(a3, axeVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((sd3) xb4Var).f = 0;
            z68 z68Var5 = new z68(2);
            sd3 sd3Var3 = (sd3) xb4Var;
            sd3Var3.i(z68Var5.a, 0, 2, false);
            int H = z68Var5.H();
            if ((H >> 2) != 16382) {
                sd3Var3.f = 0;
                throw c78.a("First frame does not start with sync code.", null);
            }
            sd3Var3.f = 0;
            this.l = H;
            yb4 yb4Var = this.f;
            String str3 = t7f.a;
            long j5 = sd3Var3.d;
            long j6 = sd3Var3.c;
            this.j.getClass();
            yo4 yo4Var3 = this.j;
            jf4 jf4Var = yo4Var3.k;
            if (jf4Var != null && ((long[]) jf4Var.b).length > 0) {
                pe0Var = new pe0(yo4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || yo4Var3.j <= 0) {
                i = 0;
                pe0Var = new pe0(yo4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = yo4Var3.c;
                tu3 tu3Var = new tu3(yo4Var3, (byte) 25);
                wq wqVar = new wq(yo4Var3, i5);
                long b2 = yo4Var3.b();
                long j7 = yo4Var3.j;
                int i7 = yo4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = yo4Var3.a;
                    j = 64 + (((((i8 != yo4Var3.b || i8 <= 0) ? 4096L : i8) * yo4Var3.g) * yo4Var3.h) / 8);
                }
                vo4 vo4Var = new vo4(tu3Var, wqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = vo4Var;
                pe0Var = vo4Var.a;
            }
            yb4Var.Z0(pe0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            vce.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        vo4 vo4Var2 = this.m;
        if (vo4Var2 != null && vo4Var2.c != null) {
            return vo4Var2.a((sd3) xb4Var, o31Var);
        }
        if (this.o == -1) {
            yo4 yo4Var4 = this.j;
            ((sd3) xb4Var).f = 0;
            sd3 sd3Var4 = (sd3) xb4Var;
            sd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            sd3Var4.i(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            sd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            z68 z68Var6 = new z68(r10);
            byte[] bArr5 = z68Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int c2 = sd3Var4.c(i9, r10 - i9, bArr5);
                if (c2 == -1) {
                    break;
                }
                i9 += c2;
            }
            z68Var6.M(i9);
            sd3Var4.f = 0;
            try {
                I = z68Var6.I();
                if (objArr == false) {
                    I *= yo4Var4.b;
                }
                j3 = yo4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw c78.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            z68 z68Var7 = this.b;
            int i10 = z68Var7.c;
            if (i10 < 32768) {
                int read = ((sd3) xb4Var).read(z68Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    z68Var7.M(i10 + read);
                } else if (z68Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    yo4 yo4Var5 = this.j;
                    String str4 = t7f.a;
                    this.g.a(j8 / yo4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = z68Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                z68Var7.O(Math.min(i13 - i12, z68Var7.a()));
            }
            this.j.getClass();
            int i14 = z68Var7.b;
            while (true) {
                int i15 = z68Var7.c - 16;
                o31 o31Var2 = this.e;
                if (i14 <= i15) {
                    z68Var7.N(i14);
                    if (blh.a(z68Var7, this.j, this.l, o31Var2)) {
                        z68Var7.N(i14);
                        j2 = o31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = z68Var7.c;
                            if (i14 > i16 - this.k) {
                                z68Var7.N(i16);
                                break;
                            }
                            z68Var7.N(i14);
                            try {
                                z = blh.a(z68Var7, this.j, this.l, o31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (z68Var7.b > z68Var7.c) {
                                z = false;
                            }
                            if (z) {
                                z68Var7.N(i14);
                                j2 = o31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        z68Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = z68Var7.b - i11;
            z68Var7.N(i11);
            this.g.e(i17, z68Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                yo4 yo4Var6 = this.j;
                String str5 = t7f.a;
                this.g.a(j9 / yo4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = z68Var7.a.length - z68Var7.c;
            if (z68Var7.a() < 16 && length < 16) {
                int a4 = z68Var7.a();
                byte[] bArr6 = z68Var7.a;
                System.arraycopy(bArr6, z68Var7.b, bArr6, 0, a4);
                z68Var7.N(0);
                z68Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var = (sd3) xb4Var;
        clh.a(sd3Var, false, false);
        z68 z68Var = new z68(4);
        sd3Var.i(z68Var.a, 0, 4, false);
        return z68Var.C() == 1716281667;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            vo4 vo4Var = this.m;
            if (vo4Var != null) {
                vo4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
        this.g = yb4Var.X0(0, 1);
        yb4Var.n0();
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
