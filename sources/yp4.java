// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yp4 implements ea4 {
    public final c38 a = new c38(4);
    public final c38 b = new c38(9);
    public final c38 c = new c38(11);
    public final c38 d = new c38();
    public final wz9 e;
    public ga4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public w40 o;
    public jmc p;

    public yp4() {
        wz9 wz9Var = new wz9(new qq3());
        wz9Var.b = -9223372036854775807L;
        wz9Var.c = new long[0];
        wz9Var.d = new long[0];
        this.e = wz9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        long j;
        long j2;
        short s;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            if (b2 == 1) {
                c38 c38Var = this.b;
                if (!((bd3) fa4Var).c(c38Var.a, 0, 9, true)) {
                    return -1;
                }
                c38Var.N(0);
                c38Var.O(4);
                int A = c38Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new w40(this.f.e0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new jmc(this.f.e0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = c38Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((bd3) fa4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                c38 c38Var2 = this.c;
                if (!((bd3) fa4Var).c(c38Var2.a, 0, 11, true)) {
                    return -1;
                }
                c38Var2.N(0);
                this.k = c38Var2.A();
                this.l = c38Var2.D();
                this.m = c38Var2.D();
                this.m = ((c38Var2.A() << 24) | this.m) * 1000;
                c38Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    jnb.c();
                    return 0;
                }
                boolean z6 = this.h;
                wz9 wz9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (wz9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((bd3) fa4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                c38 g = g((bd3) fa4Var);
                                if (g.A() == 2 && "onMetaData".equals(wz9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = wz9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            wz9Var.b = (long) (doubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = i2.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            wz9Var.c = new long[size];
                                            wz9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    wz9Var.c = new long[0];
                                                    wz9Var.d = new long[0];
                                                    break;
                                                }
                                                wz9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                wz9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = wz9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.m0(new et5(j4, wz9Var.d, wz9Var.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.m0(new nd0(-9223372036854775807L));
                                this.n = true;
                            }
                            jmc jmcVar = this.p;
                            c38 g2 = g((bd3) fa4Var);
                            jmcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new ppb(cn9.k(i5, "Video format not supported: "));
                            }
                            jmcVar.g = i4;
                            if (i4 != 5) {
                                c38 c38Var3 = jmcVar.b;
                                u7c u7cVar = (u7c) jmcVar.a;
                                c38 c38Var4 = jmcVar.c;
                                int A3 = g2.A();
                                g2.f(3);
                                byte[] bArr = g2.a;
                                j3 = -9223372036854775807L;
                                int i6 = g2.b;
                                int i7 = i6 + 1;
                                g2.b = i7;
                                int i8 = ((bArr[i6] & 255) << 24) >> 8;
                                g2.b = i6 + 2;
                                int i9 = i8 | ((bArr[i7] & 255) << 8);
                                g2.b = i6 + 3;
                                long j5 = ((i9 | (bArr[r5] & 255)) * 1000) + j2;
                                if (A3 == 0 && !jmcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    c38 c38Var5 = new c38(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    jd0 a = jd0.a(c38Var5);
                                    jmcVar.d = a.b;
                                    br4 br4Var = new br4();
                                    br4Var.r = ik7.n("video/x-flv");
                                    br4Var.s = ik7.n("video/avc");
                                    br4Var.k = a.l;
                                    br4Var.z = a.c;
                                    br4Var.A = a.d;
                                    br4Var.H = a.k;
                                    br4Var.v = a.a;
                                    ttb.v(br4Var, u7cVar);
                                    jmcVar.e = true;
                                } else if (A3 == 1 && jmcVar.e) {
                                    int i10 = jmcVar.g == 1 ? 1 : 0;
                                    if (jmcVar.f || i10 != 0) {
                                        byte[] bArr3 = c38Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - jmcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, jmcVar.d, c38Var4.a);
                                            c38Var4.N(0);
                                            int E = c38Var4.E();
                                            c38Var3.N(0);
                                            u7cVar.e(i, c38Var3);
                                            u7cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((u7c) jmcVar.a).a(j5, i10, i12, 0, null);
                                        jmcVar.f = true;
                                        z3 = true;
                                        if (z3) {
                                            z = true;
                                            z2 = true;
                                        }
                                    }
                                }
                                z3 = false;
                                if (z3) {
                                }
                            } else {
                                j3 = -9223372036854775807L;
                            }
                            z = false;
                            z2 = true;
                        }
                    } else {
                        if (!this.n) {
                            this.f.m0(new nd0(-9223372036854775807L));
                            this.n = true;
                        }
                        w40 w40Var = this.o;
                        c38 g3 = g((bd3) fa4Var);
                        u7c u7cVar2 = (u7c) w40Var.a;
                        if (w40Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            w40Var.d = i13;
                            if (i13 == 2) {
                                int i14 = w40.e[(A4 >> 2) & 3];
                                br4 br4Var2 = new br4();
                                br4Var2.r = ik7.n("video/x-flv");
                                br4Var2.s = ik7.n("audio/mpeg");
                                br4Var2.M = 1;
                                br4Var2.O = i14;
                                ttb.v(br4Var2, u7cVar2);
                                w40Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new ppb("Audio format not supported: " + w40Var.d);
                                }
                                br4 br4Var3 = new br4();
                                br4Var3.r = ik7.n("video/x-flv");
                                br4Var3.s = ik7.n(str);
                                br4Var3.M = 1;
                                br4Var3.O = 8000;
                                ttb.v(br4Var3, u7cVar2);
                                w40Var.c = true;
                            }
                            w40Var.b = true;
                        }
                        u7c u7cVar3 = (u7c) w40Var.a;
                        if (w40Var.d == 2) {
                            int a2 = g3.a();
                            u7cVar3.e(a2, g3);
                            ((u7c) w40Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !w40Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = yo2.j(new ze1(a3, bArr4), false);
                                br4 br4Var4 = new br4();
                                br4Var4.r = ik7.n("video/x-flv");
                                br4Var4.s = ik7.n("audio/mp4a-latm");
                                br4Var4.k = j6.c;
                                br4Var4.M = j6.b;
                                br4Var4.O = j6.a;
                                br4Var4.v = Collections.singletonList(bArr4);
                                ttb.v(br4Var4, u7cVar3);
                                w40Var.c = true;
                            } else if (w40Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                u7cVar3.e(a4, g3);
                                ((u7c) w40Var.a).a(j2, 1, a4, 0, null);
                            }
                            z = false;
                            z2 = true;
                            j3 = -9223372036854775807L;
                        }
                        z = true;
                        z2 = true;
                        j3 = -9223372036854775807L;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        this.i = wz9Var.b != j3 ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (!z2) {
                        return 0;
                    }
                } else {
                    j = this.m;
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                }
                int i15 = 4;
                if (s == 9) {
                }
                j3 = -9223372036854775807L;
                if (s == 18) {
                }
                ((bd3) fa4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = wz9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        c38 c38Var = this.a;
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(c38Var.a, 0, 3, false);
        c38Var.N(0);
        if (c38Var.D() == 4607062) {
            bd3Var.d(c38Var.a, 0, 2, false);
            c38Var.N(0);
            if ((c38Var.H() & ds7.Y3) == 0) {
                bd3Var.d(c38Var.a, 0, 4, false);
                c38Var.N(0);
                int m = c38Var.m();
                bd3Var.f = 0;
                bd3Var.a(m, false);
                bd3Var.d(c38Var.a, 0, 4, false);
                c38Var.N(0);
                if (c38Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
    }

    public final c38 g(bd3 bd3Var) {
        int i = this.l;
        c38 c38Var = this.d;
        byte[] bArr = c38Var.a;
        if (i > bArr.length) {
            c38Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            c38Var.N(0);
        }
        c38Var.M(this.l);
        bd3Var.c(c38Var.a, 0, this.l, false);
        return c38Var;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
