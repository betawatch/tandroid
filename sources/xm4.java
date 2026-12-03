// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xm4 implements fa4 {
    public ha4 f;
    public v7c g;
    public ak7 i;
    public zm4 j;
    public int k;
    public int l;
    public wm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final d38 b = new d38(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final u21 e = new u21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
        zm4 zm4Var;
        int i;
        k4a od0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((cd3) ga4Var).f = 0;
            cd3 cd3Var = (cd3) ga4Var;
            long e = cd3Var.e();
            ak7 a = nse.a(cd3Var, z3, z2);
            cd3Var.l((int) (cd3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((cd3) ga4Var).d(bArr, 0, bArr.length, false);
            ((cd3) ga4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            d38 d38Var = new d38(4);
            ((cd3) ga4Var).c(d38Var.a, 0, 4, false);
            if (d38Var.C() != 1716281667) {
                throw g38.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            zm4 zm4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((cd3) ga4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                af1 af1Var = new af1(i2, bArr2);
                cd3 cd3Var2 = (cd3) ga4Var;
                cd3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = af1Var.e();
                int f = af1Var.f(r10);
                int f2 = af1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    cd3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    zm4Var2 = new zm4(i2, bArr3);
                } else {
                    if (zm4Var2 == null) {
                        zf8.d();
                        return z4 ? 1 : 0;
                    }
                    ak7 ak7Var = zm4Var2.l;
                    if (f == i3) {
                        d38 d38Var2 = new d38(f2);
                        cd3Var2.c(d38Var2.a, z4 ? 1 : 0, f2, z4);
                        zm4Var2 = new zm4(zm4Var2.a, zm4Var2.b, zm4Var2.c, zm4Var2.d, zm4Var2.e, zm4Var2.g, zm4Var2.h, zm4Var2.j, nse.b(d38Var2), zm4Var2.l);
                    } else {
                        if (f == i2) {
                            d38 d38Var3 = new d38(f2);
                            cd3Var2.c(d38Var3.a, 0, f2, false);
                            d38Var3.O(i2);
                            ak7 a2 = quc.a(Arrays.asList((String[]) o9f.b(d38Var3, false, false).b));
                            if (ak7Var != null) {
                                a2 = ak7Var.b(a2);
                            }
                            zm4Var = new zm4(zm4Var2.a, zm4Var2.b, zm4Var2.c, zm4Var2.d, zm4Var2.e, zm4Var2.g, zm4Var2.h, zm4Var2.j, zm4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                cd3Var2.l(f2, false);
                            } else if (z2) {
                                cd3Var2.l(f2, false);
                            } else {
                                d38 d38Var4 = new d38(f2);
                                cd3Var2.c(d38Var4.a, 0, f2, false);
                                d38Var4.O(4);
                                ak7 ak7Var2 = new ak7(ks5.u(ui8.d(d38Var4)));
                                if (ak7Var != null) {
                                    ak7Var2 = ak7Var.b(ak7Var2);
                                }
                                zm4Var = new zm4(zm4Var2.a, zm4Var2.b, zm4Var2.c, zm4Var2.d, zm4Var2.e, zm4Var2.g, zm4Var2.h, zm4Var2.j, zm4Var2.k, ak7Var2);
                            }
                        }
                        zm4Var2 = zm4Var;
                    }
                    z4 = false;
                }
                String str = hic.a;
                this.j = zm4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            er4 c = this.j.c(bArr, this.i);
            v7c v7cVar = this.g;
            String str2 = hic.a;
            dr4 a3 = c.a();
            a3.r = jk7.n("audio/flac");
            zzb.v(a3, v7cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((cd3) ga4Var).f = 0;
            d38 d38Var5 = new d38(2);
            cd3 cd3Var3 = (cd3) ga4Var;
            cd3Var3.d(d38Var5.a, 0, 2, false);
            int H = d38Var5.H();
            if ((H >> 2) != 16382) {
                cd3Var3.f = 0;
                throw g38.a("First frame does not start with sync code.", null);
            }
            cd3Var3.f = 0;
            this.l = H;
            ha4 ha4Var = this.f;
            String str3 = hic.a;
            long j5 = cd3Var3.d;
            long j6 = cd3Var3.c;
            this.j.getClass();
            zm4 zm4Var3 = this.j;
            o17 o17Var = zm4Var3.k;
            if (o17Var != null && ((long[]) o17Var.b).length > 0) {
                od0Var = new od0(zm4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || zm4Var3.j <= 0) {
                i = 0;
                od0Var = new od0(zm4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = zm4Var3.c;
                jw3 jw3Var = new jw3(zm4Var3, (byte) 22);
                xp xpVar = new xp(zm4Var3, i5);
                long b2 = zm4Var3.b();
                long j7 = zm4Var3.j;
                int i7 = zm4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = zm4Var3.a;
                    j = 64 + (((((i8 != zm4Var3.b || i8 <= 0) ? 4096L : i8) * zm4Var3.g) * zm4Var3.h) / 8);
                }
                wm4 wm4Var = new wm4(jw3Var, xpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = wm4Var;
                od0Var = wm4Var.a;
            }
            ha4Var.m0(od0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            knb.c();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        wm4 wm4Var2 = this.m;
        if (wm4Var2 != null && wm4Var2.c != null) {
            return wm4Var2.a((cd3) ga4Var, u21Var);
        }
        if (this.o == -1) {
            zm4 zm4Var4 = this.j;
            ((cd3) ga4Var).f = 0;
            cd3 cd3Var4 = (cd3) ga4Var;
            cd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            cd3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            cd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            d38 d38Var6 = new d38(r10);
            byte[] bArr5 = d38Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int i10 = cd3Var4.i(i9, r10 - i9, bArr5);
                if (i10 == -1) {
                    break;
                }
                i9 += i10;
            }
            d38Var6.M(i9);
            cd3Var4.f = 0;
            try {
                I = d38Var6.I();
                if (objArr == false) {
                    I *= zm4Var4.b;
                }
                j3 = zm4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw g38.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            d38 d38Var7 = this.b;
            int i11 = d38Var7.c;
            if (i11 < 32768) {
                int read = ((cd3) ga4Var).read(d38Var7.a, i11, 32768 - i11);
                r3 = read == -1;
                if (!r3) {
                    d38Var7.M(i11 + read);
                } else if (d38Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    zm4 zm4Var5 = this.j;
                    String str4 = hic.a;
                    this.g.a(j8 / zm4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i12 = d38Var7.b;
            int i13 = this.n;
            int i14 = this.k;
            if (i13 < i14) {
                d38Var7.O(Math.min(i14 - i13, d38Var7.a()));
            }
            this.j.getClass();
            int i15 = d38Var7.b;
            while (true) {
                int i16 = d38Var7.c - 16;
                u21 u21Var2 = this.e;
                if (i15 <= i16) {
                    d38Var7.N(i15);
                    if (jse.a(d38Var7, this.j, this.l, u21Var2)) {
                        d38Var7.N(i15);
                        j2 = u21Var2.a;
                        break;
                    }
                    i15++;
                } else {
                    if (r3) {
                        while (true) {
                            int i17 = d38Var7.c;
                            if (i15 > i17 - this.k) {
                                d38Var7.N(i17);
                                break;
                            }
                            d38Var7.N(i15);
                            try {
                                z = jse.a(d38Var7, this.j, this.l, u21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (d38Var7.b > d38Var7.c) {
                                z = false;
                            }
                            if (z) {
                                d38Var7.N(i15);
                                j2 = u21Var2.a;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        d38Var7.N(i15);
                    }
                    j2 = -1;
                }
            }
            int i18 = d38Var7.b - i12;
            d38Var7.N(i12);
            this.g.e(i18, d38Var7);
            int i19 = this.n + i18;
            this.n = i19;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                zm4 zm4Var6 = this.j;
                String str5 = hic.a;
                this.g.a(j9 / zm4Var6.e, 1, i19, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = d38Var7.a.length - d38Var7.c;
            if (d38Var7.a() < 16 && length < 16) {
                int a4 = d38Var7.a();
                byte[] bArr6 = d38Var7.a;
                System.arraycopy(bArr6, d38Var7.b, bArr6, 0, a4);
                d38Var7.N(0);
                d38Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        cd3 cd3Var = (cd3) ga4Var;
        nse.a(cd3Var, false, false);
        d38 d38Var = new d38(4);
        cd3Var.d(d38Var.a, 0, 4, false);
        return d38Var.C() == 1716281667;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            wm4 wm4Var = this.m;
            if (wm4Var != null) {
                wm4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
        this.g = ha4Var.e0(0, 1);
        ha4Var.B();
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
