// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ys4 implements rf4 {
    public tf4 f;
    public llc g;
    public ct7 i;
    public bt4 j;
    public int k;
    public int l;
    public xs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final yd8 b = new yd8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final u41 e = new u41();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        bt4 bt4Var;
        int i;
        iga kf0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((vg3) sf4Var).f = 0;
            vg3 vg3Var = (vg3) sf4Var;
            long m = vg3Var.m();
            ct7 a = u9f.a(vg3Var, z3, z2);
            vg3Var.i((int) (vg3Var.m() - m), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((vg3) sf4Var).h(bArr, 0, bArr.length, false);
            ((vg3) sf4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            yd8 yd8Var = new yd8(4);
            ((vg3) sf4Var).f(yd8Var.a, 0, 4, false);
            if (yd8Var.C() != 1716281667) {
                throw be8.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            bt4 bt4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((vg3) sf4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                bh1 bh1Var = new bh1(i2, bArr2);
                vg3 vg3Var2 = (vg3) sf4Var;
                vg3Var2.h(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = bh1Var.e();
                int f = bh1Var.f(r10);
                int f2 = bh1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    vg3Var2.f(bArr3, z4 ? 1 : 0, 38, z4);
                    bt4Var2 = new bt4(i2, bArr3);
                } else {
                    if (bt4Var2 == null) {
                        qe8.d();
                        return z4 ? 1 : 0;
                    }
                    ct7 ct7Var = bt4Var2.l;
                    if (f == i3) {
                        yd8 yd8Var2 = new yd8(f2);
                        vg3Var2.f(yd8Var2.a, z4 ? 1 : 0, f2, z4);
                        bt4Var2 = new bt4(bt4Var2.a, bt4Var2.b, bt4Var2.c, bt4Var2.d, bt4Var2.e, bt4Var2.g, bt4Var2.h, bt4Var2.j, u9f.b(yd8Var2), bt4Var2.l);
                    } else {
                        if (f == i2) {
                            yd8 yd8Var3 = new yd8(f2);
                            vg3Var2.f(yd8Var3.a, 0, f2, false);
                            yd8Var3.O(i2);
                            ct7 a2 = oad.a(Arrays.asList((String[]) iqf.b(yd8Var3, false, false).b));
                            if (ct7Var != null) {
                                a2 = ct7Var.b(a2);
                            }
                            bt4Var = new bt4(bt4Var2.a, bt4Var2.b, bt4Var2.c, bt4Var2.d, bt4Var2.e, bt4Var2.g, bt4Var2.h, bt4Var2.j, bt4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                vg3Var2.i(f2, false);
                            } else if (z2) {
                                vg3Var2.i(f2, false);
                            } else {
                                yd8 yd8Var4 = new yd8(f2);
                                vg3Var2.f(yd8Var4.a, 0, f2, false);
                                yd8Var4.O(4);
                                ct7 ct7Var2 = new ct7(x06.u(pt8.d(yd8Var4)));
                                if (ct7Var != null) {
                                    ct7Var2 = ct7Var.b(ct7Var2);
                                }
                                bt4Var = new bt4(bt4Var2.a, bt4Var2.b, bt4Var2.c, bt4Var2.d, bt4Var2.e, bt4Var2.g, bt4Var2.h, bt4Var2.j, bt4Var2.k, ct7Var2);
                            }
                        }
                        bt4Var2 = bt4Var;
                    }
                    z4 = false;
                }
                String str = swc.a;
                this.j = bt4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            gx4 c = this.j.c(bArr, this.i);
            llc llcVar = this.g;
            String str2 = swc.a;
            fx4 a3 = c.a();
            a3.r = lt7.n("audio/flac");
            bxb.t(a3, llcVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((vg3) sf4Var).f = 0;
            yd8 yd8Var5 = new yd8(2);
            vg3 vg3Var3 = (vg3) sf4Var;
            vg3Var3.h(yd8Var5.a, 0, 2, false);
            int H = yd8Var5.H();
            if ((H >> 2) != 16382) {
                vg3Var3.f = 0;
                throw be8.a("First frame does not start with sync code.", null);
            }
            vg3Var3.f = 0;
            this.l = H;
            tf4 tf4Var = this.f;
            String str3 = swc.a;
            long j5 = vg3Var3.d;
            long j6 = vg3Var3.c;
            this.j.getClass();
            bt4 bt4Var3 = this.j;
            at4 at4Var = bt4Var3.k;
            if (at4Var != null && ((long[]) at4Var.b).length > 0) {
                kf0Var = new kf0(bt4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || bt4Var3.j <= 0) {
                i = 0;
                kf0Var = new kf0(bt4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = bt4Var3.c;
                yx3 yx3Var = new yx3(bt4Var3, (byte) 25);
                lr lrVar = new lr(bt4Var3, i5);
                long b2 = bt4Var3.b();
                long j7 = bt4Var3.j;
                int i7 = bt4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = bt4Var3.a;
                    j = 64 + (((((i8 != bt4Var3.b || i8 <= 0) ? 4096L : i8) * bt4Var3.g) * bt4Var3.h) / 8);
                }
                xs4 xs4Var = new xs4(yx3Var, lrVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = xs4Var;
                kf0Var = xs4Var.a;
            }
            tf4Var.z1(kf0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            qac.e();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        xs4 xs4Var2 = this.m;
        if (xs4Var2 != null && xs4Var2.c != null) {
            return xs4Var2.a((vg3) sf4Var, u41Var);
        }
        if (this.o == -1) {
            bt4 bt4Var4 = this.j;
            ((vg3) sf4Var).f = 0;
            vg3 vg3Var4 = (vg3) sf4Var;
            vg3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            vg3Var4.h(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            vg3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            yd8 yd8Var6 = new yd8(r10);
            byte[] bArr5 = yd8Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int c2 = vg3Var4.c(i9, r10 - i9, bArr5);
                if (c2 == -1) {
                    break;
                }
                i9 += c2;
            }
            yd8Var6.M(i9);
            vg3Var4.f = 0;
            try {
                I = yd8Var6.I();
                if (objArr == false) {
                    I *= bt4Var4.b;
                }
                j3 = bt4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw be8.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            yd8 yd8Var7 = this.b;
            int i10 = yd8Var7.c;
            if (i10 < 32768) {
                int read = ((vg3) sf4Var).read(yd8Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    yd8Var7.M(i10 + read);
                } else if (yd8Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    bt4 bt4Var5 = this.j;
                    String str4 = swc.a;
                    this.g.a(j8 / bt4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = yd8Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                yd8Var7.O(Math.min(i13 - i12, yd8Var7.a()));
            }
            this.j.getClass();
            int i14 = yd8Var7.b;
            while (true) {
                int i15 = yd8Var7.c - 16;
                u41 u41Var2 = this.e;
                if (i14 <= i15) {
                    yd8Var7.N(i14);
                    if (t9f.a(yd8Var7, this.j, this.l, u41Var2)) {
                        yd8Var7.N(i14);
                        j2 = u41Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = yd8Var7.c;
                            if (i14 > i16 - this.k) {
                                yd8Var7.N(i16);
                                break;
                            }
                            yd8Var7.N(i14);
                            try {
                                z = t9f.a(yd8Var7, this.j, this.l, u41Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (yd8Var7.b > yd8Var7.c) {
                                z = false;
                            }
                            if (z) {
                                yd8Var7.N(i14);
                                j2 = u41Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        yd8Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = yd8Var7.b - i11;
            yd8Var7.N(i11);
            this.g.e(i17, yd8Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                bt4 bt4Var6 = this.j;
                String str5 = swc.a;
                this.g.a(j9 / bt4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = yd8Var7.a.length - yd8Var7.c;
            if (yd8Var7.a() < 16 && length < 16) {
                int a4 = yd8Var7.a();
                byte[] bArr6 = yd8Var7.a;
                System.arraycopy(bArr6, yd8Var7.b, bArr6, 0, a4);
                yd8Var7.N(0);
                yd8Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var = (vg3) sf4Var;
        u9f.a(vg3Var, false, false);
        yd8 yd8Var = new yd8(4);
        vg3Var.h(yd8Var.a, 0, 4, false);
        return yd8Var.C() == 1716281667;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            xs4 xs4Var = this.m;
            if (xs4Var != null) {
                xs4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
        this.g = tf4Var.m1(0, 1);
        tf4Var.Z();
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
