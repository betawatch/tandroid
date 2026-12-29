// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xo4 implements xb4 {
    public zb4 f;
    public e0f g;
    public on7 i;
    public zo4 j;
    public int k;
    public int l;
    public wo4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final r88 b = new r88(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final p31 e = new p31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        zo4 zo4Var;
        int i;
        b9a pe0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((td3) yb4Var).f = 0;
            td3 td3Var = (td3) yb4Var;
            long l = td3Var.l();
            on7 a = voh.a(td3Var, z3, z2);
            td3Var.h((int) (td3Var.l() - l), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((td3) yb4Var).i(bArr, 0, bArr.length, false);
            ((td3) yb4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            r88 r88Var = new r88(4);
            ((td3) yb4Var).g(r88Var.a, 0, 4, false);
            if (r88Var.C() != 1716281667) {
                throw u88.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            zo4 zo4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((td3) yb4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                pf1 pf1Var = new pf1(i2, bArr2);
                td3 td3Var2 = (td3) yb4Var;
                td3Var2.i(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = pf1Var.e();
                int f = pf1Var.f(r10);
                int f2 = pf1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    td3Var2.g(bArr3, z4 ? 1 : 0, 38, z4);
                    zo4Var2 = new zo4(i2, bArr3);
                } else {
                    if (zo4Var2 == null) {
                        s98.d();
                        return z4 ? 1 : 0;
                    }
                    on7 on7Var = zo4Var2.l;
                    if (f == i3) {
                        r88 r88Var2 = new r88(f2);
                        td3Var2.g(r88Var2.a, z4 ? 1 : 0, f2, z4);
                        zo4Var2 = new zo4(zo4Var2.a, zo4Var2.b, zo4Var2.c, zo4Var2.d, zo4Var2.e, zo4Var2.g, zo4Var2.h, zo4Var2.j, voh.b(r88Var2), zo4Var2.l);
                    } else {
                        if (f == i2) {
                            r88 r88Var3 = new r88(f2);
                            td3Var2.g(r88Var3.a, 0, f2, false);
                            r88Var3.O(i2);
                            on7 a2 = mpf.a(Arrays.asList(b6i.b(r88Var3, false, false).a));
                            if (on7Var != null) {
                                a2 = on7Var.b(a2);
                            }
                            zo4Var = new zo4(zo4Var2.a, zo4Var2.b, zo4Var2.c, zo4Var2.d, zo4Var2.e, zo4Var2.g, zo4Var2.h, zo4Var2.j, zo4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                td3Var2.h(f2, false);
                            } else if (z2) {
                                td3Var2.h(f2, false);
                            } else {
                                r88 r88Var4 = new r88(f2);
                                td3Var2.g(r88Var4.a, 0, f2, false);
                                r88Var4.O(4);
                                on7 on7Var2 = new on7(fv5.u(tn8.d(r88Var4)));
                                if (on7Var != null) {
                                    on7Var2 = on7Var.b(on7Var2);
                                }
                                zo4Var = new zo4(zo4Var2.a, zo4Var2.b, zo4Var2.c, zo4Var2.d, zo4Var2.e, zo4Var2.g, zo4Var2.h, zo4Var2.j, zo4Var2.k, on7Var2);
                            }
                        }
                        zo4Var2 = zo4Var;
                    }
                    z4 = false;
                }
                String str = lbf.a;
                this.j = zo4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            et4 c = this.j.c(bArr, this.i);
            e0f e0fVar = this.g;
            String str2 = lbf.a;
            dt4 a3 = c.a();
            a3.r = xn7.n("audio/flac");
            mob.u(a3, e0fVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((td3) yb4Var).f = 0;
            r88 r88Var5 = new r88(2);
            td3 td3Var3 = (td3) yb4Var;
            td3Var3.i(r88Var5.a, 0, 2, false);
            int H = r88Var5.H();
            if ((H >> 2) != 16382) {
                td3Var3.f = 0;
                throw u88.a("First frame does not start with sync code.", null);
            }
            td3Var3.f = 0;
            this.l = H;
            zb4 zb4Var = this.f;
            String str3 = lbf.a;
            long j5 = td3Var3.d;
            long j6 = td3Var3.c;
            this.j.getClass();
            zo4 zo4Var3 = this.j;
            kf4 kf4Var = zo4Var3.k;
            if (kf4Var != null && ((long[]) kf4Var.b).length > 0) {
                pe0Var = new pe0(zo4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || zo4Var3.j <= 0) {
                i = 0;
                pe0Var = new pe0(zo4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = zo4Var3.c;
                uu3 uu3Var = new uu3(zo4Var3, (byte) 25);
                wq wqVar = new wq(zo4Var3, i5);
                long b2 = zo4Var3.b();
                long j7 = zo4Var3.j;
                int i7 = zo4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = zo4Var3.a;
                    j = 64 + (((((i8 != zo4Var3.b || i8 <= 0) ? 4096L : i8) * zo4Var3.g) * zo4Var3.h) / 8);
                }
                wo4 wo4Var = new wo4(uu3Var, wqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = wo4Var;
                pe0Var = wo4Var.a;
            }
            zb4Var.h1(pe0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            rfe.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        wo4 wo4Var2 = this.m;
        if (wo4Var2 != null && wo4Var2.c != null) {
            return wo4Var2.a((td3) yb4Var, p31Var);
        }
        if (this.o == -1) {
            zo4 zo4Var4 = this.j;
            ((td3) yb4Var).f = 0;
            td3 td3Var4 = (td3) yb4Var;
            td3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            td3Var4.i(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            td3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            r88 r88Var6 = new r88(r10);
            byte[] bArr5 = r88Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int c2 = td3Var4.c(i9, r10 - i9, bArr5);
                if (c2 == -1) {
                    break;
                }
                i9 += c2;
            }
            r88Var6.M(i9);
            td3Var4.f = 0;
            try {
                I = r88Var6.I();
                if (objArr == false) {
                    I *= zo4Var4.b;
                }
                j3 = zo4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw u88.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            r88 r88Var7 = this.b;
            int i10 = r88Var7.c;
            if (i10 < 32768) {
                int read = ((td3) yb4Var).read(r88Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    r88Var7.M(i10 + read);
                } else if (r88Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    zo4 zo4Var5 = this.j;
                    String str4 = lbf.a;
                    this.g.a(j8 / zo4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = r88Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                r88Var7.O(Math.min(i13 - i12, r88Var7.a()));
            }
            this.j.getClass();
            int i14 = r88Var7.b;
            while (true) {
                int i15 = r88Var7.c - 16;
                p31 p31Var2 = this.e;
                if (i14 <= i15) {
                    r88Var7.N(i14);
                    if (soh.a(r88Var7, this.j, this.l, p31Var2)) {
                        r88Var7.N(i14);
                        j2 = p31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = r88Var7.c;
                            if (i14 > i16 - this.k) {
                                r88Var7.N(i16);
                                break;
                            }
                            r88Var7.N(i14);
                            try {
                                z = soh.a(r88Var7, this.j, this.l, p31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (r88Var7.b > r88Var7.c) {
                                z = false;
                            }
                            if (z) {
                                r88Var7.N(i14);
                                j2 = p31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        r88Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = r88Var7.b - i11;
            r88Var7.N(i11);
            this.g.e(i17, r88Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                zo4 zo4Var6 = this.j;
                String str5 = lbf.a;
                this.g.a(j9 / zo4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = r88Var7.a.length - r88Var7.c;
            if (r88Var7.a() < 16 && length < 16) {
                int a4 = r88Var7.a();
                byte[] bArr6 = r88Var7.a;
                System.arraycopy(bArr6, r88Var7.b, bArr6, 0, a4);
                r88Var7.N(0);
                r88Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        td3 td3Var = (td3) yb4Var;
        voh.a(td3Var, false, false);
        r88 r88Var = new r88(4);
        td3Var.i(r88Var.a, 0, 4, false);
        return r88Var.C() == 1716281667;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            wo4 wo4Var = this.m;
            if (wo4Var != null) {
                wo4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
        this.g = zb4Var.Z0(0, 1);
        zb4Var.z0();
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
