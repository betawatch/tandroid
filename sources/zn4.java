// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zn4 implements za4 {
    public bb4 f;
    public wbc g;
    public hm7 i;
    public bo4 j;
    public int k;
    public int l;
    public yn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final p68 b = new p68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new e31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, e31 e31Var) {
        bo4 bo4Var;
        int i;
        u7a zd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((yd3) ab4Var).f = 0;
            yd3 yd3Var = (yd3) ab4Var;
            long g = yd3Var.g();
            hm7 a = qwe.a(yd3Var, z3, z2);
            yd3Var.l((int) (yd3Var.g() - g), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((yd3) ab4Var).f(bArr, 0, bArr.length, false);
            ((yd3) ab4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            p68 p68Var = new p68(4);
            ((yd3) ab4Var).d(p68Var.a, 0, 4, false);
            if (p68Var.C() != 1716281667) {
                throw s68.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            bo4 bo4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((yd3) ab4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                nf1 nf1Var = new nf1(i2, bArr2);
                yd3 yd3Var2 = (yd3) ab4Var;
                yd3Var2.f(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = nf1Var.e();
                int f = nf1Var.f(r10);
                int f2 = nf1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    yd3Var2.d(bArr3, z4 ? 1 : 0, 38, z4);
                    bo4Var2 = new bo4(i2, bArr3);
                } else {
                    if (bo4Var2 == null) {
                        fd8.h();
                        return z4 ? 1 : 0;
                    }
                    hm7 hm7Var = bo4Var2.l;
                    if (f == i3) {
                        p68 p68Var2 = new p68(f2);
                        yd3Var2.d(p68Var2.a, z4 ? 1 : 0, f2, z4);
                        bo4Var2 = new bo4(bo4Var2.a, bo4Var2.b, bo4Var2.c, bo4Var2.d, bo4Var2.e, bo4Var2.g, bo4Var2.h, bo4Var2.j, qwe.b(p68Var2), bo4Var2.l);
                    } else {
                        if (f == i2) {
                            p68 p68Var3 = new p68(f2);
                            yd3Var2.d(p68Var3.a, 0, f2, false);
                            p68Var3.O(i2);
                            hm7 a2 = qyc.a(Arrays.asList((String[]) tdf.b(p68Var3, false, false).b));
                            if (hm7Var != null) {
                                a2 = hm7Var.b(a2);
                            }
                            bo4Var = new bo4(bo4Var2.a, bo4Var2.b, bo4Var2.c, bo4Var2.d, bo4Var2.e, bo4Var2.g, bo4Var2.h, bo4Var2.j, bo4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                yd3Var2.l(f2, false);
                            } else if (z2) {
                                yd3Var2.l(f2, false);
                            } else {
                                p68 p68Var4 = new p68(f2);
                                yd3Var2.d(p68Var4.a, 0, f2, false);
                                p68Var4.O(4);
                                hm7 hm7Var2 = new hm7(wu5.u(hm8.d(p68Var4)));
                                if (hm7Var != null) {
                                    hm7Var2 = hm7Var.b(hm7Var2);
                                }
                                bo4Var = new bo4(bo4Var2.a, bo4Var2.b, bo4Var2.c, bo4Var2.d, bo4Var2.e, bo4Var2.g, bo4Var2.h, bo4Var2.j, bo4Var2.k, hm7Var2);
                            }
                        }
                        bo4Var2 = bo4Var;
                    }
                    z4 = false;
                }
                String str = gmc.a;
                this.j = bo4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            fs4 c = this.j.c(bArr, this.i);
            wbc wbcVar = this.g;
            String str2 = gmc.a;
            es4 a3 = c.a();
            a3.r = qm7.n("audio/flac");
            c4c.v(a3, wbcVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((yd3) ab4Var).f = 0;
            p68 p68Var5 = new p68(2);
            yd3 yd3Var3 = (yd3) ab4Var;
            yd3Var3.f(p68Var5.a, 0, 2, false);
            int H = p68Var5.H();
            if ((H >> 2) != 16382) {
                yd3Var3.f = 0;
                throw s68.a("First frame does not start with sync code.", null);
            }
            yd3Var3.f = 0;
            this.l = H;
            bb4 bb4Var = this.f;
            String str3 = gmc.a;
            long j5 = yd3Var3.d;
            long j6 = yd3Var3.c;
            this.j.getClass();
            bo4 bo4Var3 = this.j;
            r37 r37Var = bo4Var3.k;
            if (r37Var != null && ((long[]) r37Var.b).length > 0) {
                zd0Var = new zd0(bo4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || bo4Var3.j <= 0) {
                i = 0;
                zd0Var = new zd0(bo4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = bo4Var3.c;
                ex3 ex3Var = new ex3(bo4Var3, (byte) 22);
                kq kqVar = new kq(bo4Var3, i5);
                long b2 = bo4Var3.b();
                long j7 = bo4Var3.j;
                int i7 = bo4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = bo4Var3.a;
                    j = 64 + (((((i8 != bo4Var3.b || i8 <= 0) ? 4096L : i8) * bo4Var3.g) * bo4Var3.h) / 8);
                }
                yn4 yn4Var = new yn4(ex3Var, kqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = yn4Var;
                zd0Var = yn4Var.a;
            }
            bb4Var.w0(zd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            irb.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        yn4 yn4Var2 = this.m;
        if (yn4Var2 != null && yn4Var2.c != null) {
            return yn4Var2.a((yd3) ab4Var, e31Var);
        }
        if (this.o == -1) {
            bo4 bo4Var4 = this.j;
            ((yd3) ab4Var).f = 0;
            yd3 yd3Var4 = (yd3) ab4Var;
            yd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            yd3Var4.f(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            yd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            p68 p68Var6 = new p68(r10);
            byte[] bArr5 = p68Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int e2 = yd3Var4.e(i9, r10 - i9, bArr5);
                if (e2 == -1) {
                    break;
                }
                i9 += e2;
            }
            p68Var6.M(i9);
            yd3Var4.f = 0;
            try {
                I = p68Var6.I();
                if (objArr == false) {
                    I *= bo4Var4.b;
                }
                j3 = bo4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw s68.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            p68 p68Var7 = this.b;
            int i10 = p68Var7.c;
            if (i10 < 32768) {
                int read = ((yd3) ab4Var).read(p68Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    p68Var7.M(i10 + read);
                } else if (p68Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    bo4 bo4Var5 = this.j;
                    String str4 = gmc.a;
                    this.g.a(j8 / bo4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = p68Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                p68Var7.O(Math.min(i13 - i12, p68Var7.a()));
            }
            this.j.getClass();
            int i14 = p68Var7.b;
            while (true) {
                int i15 = p68Var7.c - 16;
                e31 e31Var2 = this.e;
                if (i14 <= i15) {
                    p68Var7.N(i14);
                    if (mwe.a(p68Var7, this.j, this.l, e31Var2)) {
                        p68Var7.N(i14);
                        j2 = e31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = p68Var7.c;
                            if (i14 > i16 - this.k) {
                                p68Var7.N(i16);
                                break;
                            }
                            p68Var7.N(i14);
                            try {
                                z = mwe.a(p68Var7, this.j, this.l, e31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (p68Var7.b > p68Var7.c) {
                                z = false;
                            }
                            if (z) {
                                p68Var7.N(i14);
                                j2 = e31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        p68Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = p68Var7.b - i11;
            p68Var7.N(i11);
            this.g.e(i17, p68Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                bo4 bo4Var6 = this.j;
                String str5 = gmc.a;
                this.g.a(j9 / bo4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = p68Var7.a.length - p68Var7.c;
            if (p68Var7.a() < 16 && length < 16) {
                int a4 = p68Var7.a();
                byte[] bArr6 = p68Var7.a;
                System.arraycopy(bArr6, p68Var7.b, bArr6, 0, a4);
                p68Var7.N(0);
                p68Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        yd3 yd3Var = (yd3) ab4Var;
        qwe.a(yd3Var, false, false);
        p68 p68Var = new p68(4);
        yd3Var.f(p68Var.a, 0, 4, false);
        return p68Var.C() == 1716281667;
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            yn4 yn4Var = this.m;
            if (yn4Var != null) {
                yn4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        this.g = bb4Var.m0(0, 1);
        bb4Var.C();
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
