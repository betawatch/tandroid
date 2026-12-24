// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zn4 implements za4 {
    public bb4 f;
    public wec g;
    public pn7 i;
    public bo4 j;
    public int k;
    public int l;
    public yn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final m88 b = new m88(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final b31 e = new b31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
        bo4 bo4Var;
        int i;
        v9a zd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((sd3) ab4Var).f = 0;
            sd3 sd3Var = (sd3) ab4Var;
            long e = sd3Var.e();
            pn7 a = e0f.a(sd3Var, z3, z2);
            sd3Var.m((int) (sd3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((sd3) ab4Var).d(bArr, 0, bArr.length, false);
            ((sd3) ab4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            m88 m88Var = new m88(4);
            ((sd3) ab4Var).c(m88Var.a, 0, 4, false);
            if (m88Var.C() != 1716281667) {
                throw p88.a("Failed to read FLAC stream marker.", null);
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
                ((sd3) ab4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                jf1 jf1Var = new jf1(i2, bArr2);
                sd3 sd3Var2 = (sd3) ab4Var;
                sd3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = jf1Var.e();
                int f = jf1Var.f(r10);
                int f2 = jf1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    sd3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    bo4Var2 = new bo4(i2, bArr3);
                } else {
                    if (bo4Var2 == null) {
                        ze8.h();
                        return z4 ? 1 : 0;
                    }
                    pn7 pn7Var = bo4Var2.l;
                    if (f == i3) {
                        m88 m88Var2 = new m88(f2);
                        sd3Var2.c(m88Var2.a, z4 ? 1 : 0, f2, z4);
                        bo4Var2 = new bo4(bo4Var2.a, bo4Var2.b, bo4Var2.c, bo4Var2.d, bo4Var2.e, bo4Var2.g, bo4Var2.h, bo4Var2.j, e0f.b(m88Var2), bo4Var2.l);
                    } else {
                        if (f == i2) {
                            m88 m88Var3 = new m88(f2);
                            sd3Var2.c(m88Var3.a, 0, f2, false);
                            m88Var3.O(i2);
                            pn7 a2 = k2d.a(Arrays.asList((String[]) nhf.b(m88Var3, false, false).b));
                            if (pn7Var != null) {
                                a2 = pn7Var.b(a2);
                            }
                            bo4Var = new bo4(bo4Var2.a, bo4Var2.b, bo4Var2.c, bo4Var2.d, bo4Var2.e, bo4Var2.g, bo4Var2.h, bo4Var2.j, bo4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                sd3Var2.m(f2, false);
                            } else if (z2) {
                                sd3Var2.m(f2, false);
                            } else {
                                m88 m88Var4 = new m88(f2);
                                sd3Var2.c(m88Var4.a, 0, f2, false);
                                m88Var4.O(4);
                                pn7 pn7Var2 = new pn7(lv5.u(do8.d(m88Var4)));
                                if (pn7Var != null) {
                                    pn7Var2 = pn7Var.b(pn7Var2);
                                }
                                bo4Var = new bo4(bo4Var2.a, bo4Var2.b, bo4Var2.c, bo4Var2.d, bo4Var2.e, bo4Var2.g, bo4Var2.h, bo4Var2.j, bo4Var2.k, pn7Var2);
                            }
                        }
                        bo4Var2 = bo4Var;
                    }
                    z4 = false;
                }
                String str = spc.a;
                this.j = bo4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            is4 c = this.j.c(bArr, this.i);
            wec wecVar = this.g;
            String str2 = spc.a;
            hs4 a3 = c.a();
            a3.r = yn7.n("audio/flac");
            m0c.v(a3, wecVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((sd3) ab4Var).f = 0;
            m88 m88Var5 = new m88(2);
            sd3 sd3Var3 = (sd3) ab4Var;
            sd3Var3.d(m88Var5.a, 0, 2, false);
            int H = m88Var5.H();
            if ((H >> 2) != 16382) {
                sd3Var3.f = 0;
                throw p88.a("First frame does not start with sync code.", null);
            }
            sd3Var3.f = 0;
            this.l = H;
            bb4 bb4Var = this.f;
            String str3 = spc.a;
            long j5 = sd3Var3.d;
            long j6 = sd3Var3.c;
            this.j.getClass();
            bo4 bo4Var3 = this.j;
            a57 a57Var = bo4Var3.k;
            if (a57Var != null && ((long[]) a57Var.b).length > 0) {
                zd0Var = new zd0(bo4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || bo4Var3.j <= 0) {
                i = 0;
                zd0Var = new zd0(bo4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = bo4Var3.c;
                dx3 dx3Var = new dx3(bo4Var3, (byte) 23);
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
                yn4 yn4Var = new yn4(dx3Var, kqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = yn4Var;
                zd0Var = yn4Var.a;
            }
            bb4Var.u0(zd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            cub.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        yn4 yn4Var2 = this.m;
        if (yn4Var2 != null && yn4Var2.c != null) {
            return yn4Var2.a((sd3) ab4Var, b31Var);
        }
        if (this.o == -1) {
            bo4 bo4Var4 = this.j;
            ((sd3) ab4Var).f = 0;
            sd3 sd3Var4 = (sd3) ab4Var;
            sd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            sd3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            sd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            m88 m88Var6 = new m88(r10);
            byte[] bArr5 = m88Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = sd3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            m88Var6.M(i9);
            sd3Var4.f = 0;
            try {
                I = m88Var6.I();
                if (objArr == false) {
                    I *= bo4Var4.b;
                }
                j3 = bo4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw p88.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            m88 m88Var7 = this.b;
            int i10 = m88Var7.c;
            if (i10 < 32768) {
                int read = ((sd3) ab4Var).read(m88Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    m88Var7.M(i10 + read);
                } else if (m88Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    bo4 bo4Var5 = this.j;
                    String str4 = spc.a;
                    this.g.a(j8 / bo4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = m88Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                m88Var7.O(Math.min(i13 - i12, m88Var7.a()));
            }
            this.j.getClass();
            int i14 = m88Var7.b;
            while (true) {
                int i15 = m88Var7.c - 16;
                b31 b31Var2 = this.e;
                if (i14 <= i15) {
                    m88Var7.N(i14);
                    if (yze.a(m88Var7, this.j, this.l, b31Var2)) {
                        m88Var7.N(i14);
                        j2 = b31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = m88Var7.c;
                            if (i14 > i16 - this.k) {
                                m88Var7.N(i16);
                                break;
                            }
                            m88Var7.N(i14);
                            try {
                                z = yze.a(m88Var7, this.j, this.l, b31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (m88Var7.b > m88Var7.c) {
                                z = false;
                            }
                            if (z) {
                                m88Var7.N(i14);
                                j2 = b31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        m88Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = m88Var7.b - i11;
            m88Var7.N(i11);
            this.g.e(i17, m88Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                bo4 bo4Var6 = this.j;
                String str5 = spc.a;
                this.g.a(j9 / bo4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = m88Var7.a.length - m88Var7.c;
            if (m88Var7.a() < 16 && length < 16) {
                int a4 = m88Var7.a();
                byte[] bArr6 = m88Var7.a;
                System.arraycopy(bArr6, m88Var7.b, bArr6, 0, a4);
                m88Var7.N(0);
                m88Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        sd3 sd3Var = (sd3) ab4Var;
        e0f.a(sd3Var, false, false);
        m88 m88Var = new m88(4);
        sd3Var.d(m88Var.a, 0, 4, false);
        return m88Var.C() == 1716281667;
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
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        this.g = bb4Var.r0(0, 1);
        bb4Var.j0();
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
