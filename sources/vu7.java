// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vu7 implements rf4 {
    public static final rs7 w = new rs7((byte) 1);
    public final int a;
    public final long b;
    public final yd8 c;
    public final lv7 d;
    public final z35 e;
    public final ci3 f;
    public final jv3 g;
    public tf4 h;
    public llc i;
    public llc j;
    public int k;
    public ct7 l;
    public ct7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public nga s;
    public boolean t;
    public boolean u;
    public long v;

    public vu7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new yd8(10);
        this.d = new lv7();
        this.e = new z35();
        this.n = -9223372036854775807L;
        this.f = new ci3((byte) 14);
        jv3 jv3Var = new jv3();
        this.g = jv3Var;
        this.j = jv3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (xz8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((n4c) r10).a.equals("TLEN") == false) goto L152;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0663  */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        z35 z35Var;
        lv7 lv7Var;
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        int i3;
        long j5;
        int i4;
        boolean z;
        int f;
        ?? r4;
        int i5;
        int i6;
        int m;
        long[] jArr;
        int i7;
        int i8;
        xu7 xu7Var;
        boolean z2;
        ct7 ct7Var;
        int i9;
        nga gy2Var;
        ct7 ct7Var2;
        nga ngaVar;
        boolean z3;
        nga ngaVar2;
        nga gy2Var2;
        ct7 ct7Var3;
        at7 at7Var;
        at7 at7Var2;
        char c;
        long X;
        z35 z35Var2;
        int A;
        this.i.getClass();
        String str = swc.a;
        int i10 = this.k;
        z35 z35Var3 = this.e;
        lv7 lv7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((vg3) sf4Var, false);
            } catch (EOFException unused) {
                z35Var = z35Var3;
                lv7Var = lv7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            yd8 yd8Var = new yd8(lv7Var2.c);
            j2 = 1;
            ((vg3) sf4Var).h(yd8Var.a, 0, lv7Var2.c, false);
            int i11 = lv7Var2.a & 1;
            byte b = lv7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (yd8Var.c >= i12 + 4) {
                yd8Var.N(i12);
                i6 = yd8Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        vg3 vg3Var = (vg3) sf4Var;
                        long j6 = vg3Var.c;
                        long j7 = vg3Var.d;
                        yd8Var.O(6);
                        long j8 = j7 + lv7Var2.c;
                        long m2 = j8 + yd8Var.m();
                        int m3 = yd8Var.m();
                        if (m3 <= 0) {
                            z35Var2 = z35Var3;
                            lv7Var = lv7Var2;
                        } else {
                            z35 z35Var4 = z35Var3;
                            long e0 = swc.e0(lv7Var2.d, (m3 * lv7Var2.g) - 1);
                            int H = yd8Var.H();
                            int H2 = yd8Var.H();
                            int H3 = yd8Var.H();
                            yd8Var.O(2);
                            lv7Var = lv7Var2;
                            long j9 = j7 + lv7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                z35Var2 = z35Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = yd8Var.A();
                                    } else if (H3 == 2) {
                                        A = yd8Var.H();
                                    } else if (H3 == 3) {
                                        A = yd8Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = yd8Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    z35Var4 = z35Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = k09.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        b2e.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = k09.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        b2e.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    gy2Var = new rxc(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            vg3Var.i(lv7Var.c, false);
                            z35Var = z35Var2;
                            ct7Var2 = this.l;
                            vg3 vg3Var2 = (vg3) sf4Var;
                            long j10 = vg3Var2.d;
                            if (ct7Var2 != null) {
                            }
                            ngaVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = ngaVar2;
                            this.i.d(ngaVar2.h());
                            this.h.z1(this.s);
                            ct7Var3 = this.l;
                            if (ct7Var3 == null) {
                            }
                            ct7Var3 = this.m;
                            fx4 fx4Var = new fx4();
                            fx4Var.r = lt7.n("audio/mpeg");
                            fx4Var.s = lt7.n(lv7Var.b);
                            fx4Var.t = TLObject.FLAG_12;
                            fx4Var.M = lv7Var.e;
                            fx4Var.O = lv7Var.d;
                            fx4Var.Q = z35Var.a;
                            fx4Var.R = z35Var.b;
                            fx4Var.l = ct7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            bxb.t(fx4Var, this.j);
                            this.p = vg3Var2.d;
                        }
                        gy2Var = null;
                        vg3Var.i(lv7Var.c, false);
                        z35Var = z35Var2;
                        ct7Var2 = this.l;
                        vg3 vg3Var22 = (vg3) sf4Var;
                        long j102 = vg3Var22.d;
                        if (ct7Var2 != null) {
                        }
                        ngaVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = ngaVar2;
                        this.i.d(ngaVar2.h());
                        this.h.z1(this.s);
                        ct7Var3 = this.l;
                        if (ct7Var3 == null) {
                        }
                        ct7Var3 = this.m;
                        fx4 fx4Var2 = new fx4();
                        fx4Var2.r = lt7.n("audio/mpeg");
                        fx4Var2.s = lt7.n(lv7Var.b);
                        fx4Var2.t = TLObject.FLAG_12;
                        fx4Var2.M = lv7Var.e;
                        fx4Var2.O = lv7Var.d;
                        fx4Var2.Q = z35Var.a;
                        fx4Var2.R = z35Var.b;
                        fx4Var2.l = ct7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        bxb.t(fx4Var2, this.j);
                        this.p = vg3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((vg3) sf4Var).f = 0;
                        z35Var = z35Var3;
                        lv7Var = lv7Var2;
                        gy2Var = null;
                        ct7Var2 = this.l;
                        vg3 vg3Var222 = (vg3) sf4Var;
                        long j1022 = vg3Var222.d;
                        if (ct7Var2 != null) {
                            at7[] at7VarArr = ct7Var2.a;
                            int length = at7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    at7Var = null;
                                    break;
                                }
                                at7 at7Var3 = at7VarArr[i15];
                                if (ut7.class.isAssignableFrom(at7Var3.getClass())) {
                                    at7Var = (at7) ut7.class.cast(at7Var3);
                                }
                                at7Var = null;
                                if (at7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            ut7 ut7Var = (ut7) at7Var;
                            if (ut7Var != null) {
                                int[] iArr = ut7Var.e;
                                at7[] at7VarArr2 = ct7Var2.a;
                                int length2 = at7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        at7Var2 = null;
                                        break;
                                    }
                                    at7 at7Var4 = at7VarArr2[i16];
                                    if (n4c.class.isAssignableFrom(at7Var4.getClass())) {
                                        at7Var2 = (at7) n4c.class.cast(at7Var4);
                                    }
                                    at7Var2 = null;
                                    if (at7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                n4c n4cVar = (n4c) at7Var2;
                                if (n4cVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = swc.X(Long.parseLong((String) n4cVar.c.get(0)));
                                }
                                int length3 = iArr.length;
                                int i17 = length3 + 1;
                                long[] jArr5 = new long[i17];
                                long[] jArr6 = new long[i17];
                                jArr5[c] = j1022;
                                jArr6[c] = 0;
                                long j11 = 0;
                                int i18 = 1;
                                while (i18 <= length3) {
                                    int i19 = i18 - 1;
                                    long j12 = j1022 + ut7Var.c + iArr[i19];
                                    j11 += ut7Var.d + ut7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                ngaVar = new vt7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (ngaVar == null) {
                                        if (gy2Var == null) {
                                            gy2Var = g(vg3Var222);
                                        }
                                        ngaVar = gy2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !ngaVar.c()) {
                                        gy2Var2 = new w16(ngaVar.h(), vg3Var222.d, ngaVar.a());
                                    } else if ((ngaVar instanceof gy2) || ngaVar.c() || (i1422 & 1) == 0) {
                                        ngaVar2 = ngaVar;
                                    } else {
                                        long h = ngaVar.h();
                                        long a = ngaVar.a() != -1 ? ngaVar.a() : vg3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            ngaVar2 = g(vg3Var222);
                                        } else {
                                            long b2 = ngaVar.b() != -1 ? ngaVar.b() : 0L;
                                            int a2 = jhf.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                ngaVar2 = g(vg3Var222);
                                            } else {
                                                gy2Var2 = new gy2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    ngaVar2 = gy2Var2;
                                } else {
                                    ngaVar2 = new mga(-9223372036854775807L);
                                }
                                this.s = ngaVar2;
                                this.i.d(ngaVar2.h());
                                this.h.z1(this.s);
                                ct7Var3 = this.l;
                                if (ct7Var3 == null && (i1422 & 8) == 0) {
                                    ct7 ct7Var4 = this.m;
                                    if (ct7Var4 != null) {
                                        ct7Var3 = ct7Var3.b(ct7Var4);
                                    }
                                } else {
                                    ct7Var3 = this.m;
                                }
                                fx4 fx4Var22 = new fx4();
                                fx4Var22.r = lt7.n("audio/mpeg");
                                fx4Var22.s = lt7.n(lv7Var.b);
                                fx4Var22.t = TLObject.FLAG_12;
                                fx4Var22.M = lv7Var.e;
                                fx4Var22.O = lv7Var.d;
                                fx4Var22.Q = z35Var.a;
                                fx4Var22.R = z35Var.b;
                                fx4Var22.l = ct7Var3;
                                if (this.s.g() != -2147483647) {
                                    fx4Var22.i = this.s.g();
                                }
                                bxb.t(fx4Var22, this.j);
                                this.p = vg3Var222.d;
                            }
                        }
                        ngaVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = ngaVar2;
                        this.i.d(ngaVar2.h());
                        this.h.z1(this.s);
                        ct7Var3 = this.l;
                        if (ct7Var3 == null) {
                        }
                        ct7Var3 = this.m;
                        fx4 fx4Var222 = new fx4();
                        fx4Var222.r = lt7.n("audio/mpeg");
                        fx4Var222.s = lt7.n(lv7Var.b);
                        fx4Var222.t = TLObject.FLAG_12;
                        fx4Var222.M = lv7Var.e;
                        fx4Var222.O = lv7Var.d;
                        fx4Var222.Q = z35Var.a;
                        fx4Var222.R = z35Var.b;
                        fx4Var222.l = ct7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        bxb.t(fx4Var222, this.j);
                        this.p = vg3Var222.d;
                    }
                }
                lv7Var = lv7Var2;
                m = yd8Var.m();
                int E = (m & 1) != 0 ? yd8Var.E() : -1;
                long C = (m & 2) != 0 ? yd8Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = yd8Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    yd8Var.O(4);
                }
                if (yd8Var.a() >= 24) {
                    String y = yd8Var.y(9, StandardCharsets.UTF_8);
                    yd8Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(yd8Var.m());
                    int H4 = yd8Var.H();
                    int H5 = yd8Var.H();
                    wu7 a3 = wu7.a(H4);
                    wu7 a4 = wu7.a(H5);
                    xu7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new xu7(intBitsToFloat, a3, a4);
                    yd8Var.O(2);
                    int D = yd8Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    xu7Var = null;
                }
                long j13 = E;
                az6 az6Var = new az6();
                lv7 lv7Var3 = new lv7();
                lv7Var3.a = lv7Var.a;
                lv7Var3.b = lv7Var.b;
                lv7Var3.c = lv7Var.c;
                lv7Var3.d = lv7Var.d;
                lv7Var3.e = lv7Var.e;
                lv7Var3.f = lv7Var.f;
                lv7Var3.g = lv7Var.g;
                az6Var.d = lv7Var3;
                az6Var.a = j13;
                az6Var.b = i8;
                az6Var.c = i7;
                lv7 lv7Var4 = (lv7) az6Var.d;
                z35Var = z35Var3;
                if ((z35Var.a != -1 || z35Var.b == -1) && i8 != -1 && i7 != -1) {
                    z35Var.a = i8;
                    z35Var.b = i7;
                }
                if (xu7Var != null) {
                    z2 = false;
                    ct7Var = new ct7(xu7Var);
                } else {
                    z2 = false;
                    ct7Var = null;
                }
                this.m = ct7Var;
                vg3 vg3Var3 = (vg3) sf4Var;
                long j14 = vg3Var3.d;
                vg3Var3.i(lv7Var.c, z2);
                long j15 = vg3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = az6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = k09.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            b2e.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        gy2Var = new iqd(j14, lv7Var4.c, a5, C, jArr);
                        ct7Var2 = this.l;
                        vg3 vg3Var2222 = (vg3) sf4Var;
                        long j10222 = vg3Var2222.d;
                        if (ct7Var2 != null) {
                        }
                        ngaVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = ngaVar2;
                        this.i.d(ngaVar2.h());
                        this.h.z1(this.s);
                        ct7Var3 = this.l;
                        if (ct7Var3 == null) {
                        }
                        ct7Var3 = this.m;
                        fx4 fx4Var2222 = new fx4();
                        fx4Var2222.r = lt7.n("audio/mpeg");
                        fx4Var2222.s = lt7.n(lv7Var.b);
                        fx4Var2222.t = TLObject.FLAG_12;
                        fx4Var2222.M = lv7Var.e;
                        fx4Var2222.O = lv7Var.d;
                        fx4Var2222.Q = z35Var.a;
                        fx4Var2222.R = z35Var.b;
                        fx4Var2222.l = ct7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        bxb.t(fx4Var2222, this.j);
                        this.p = vg3Var2222.d;
                    }
                    gy2Var = null;
                    ct7Var2 = this.l;
                    vg3 vg3Var22222 = (vg3) sf4Var;
                    long j102222 = vg3Var22222.d;
                    if (ct7Var2 != null) {
                    }
                    ngaVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = ngaVar2;
                    this.i.d(ngaVar2.h());
                    this.h.z1(this.s);
                    ct7Var3 = this.l;
                    if (ct7Var3 == null) {
                    }
                    ct7Var3 = this.m;
                    fx4 fx4Var22222 = new fx4();
                    fx4Var22222.r = lt7.n("audio/mpeg");
                    fx4Var22222.s = lt7.n(lv7Var.b);
                    fx4Var22222.t = TLObject.FLAG_12;
                    fx4Var22222.M = lv7Var.e;
                    fx4Var22222.O = lv7Var.d;
                    fx4Var22222.Q = z35Var.a;
                    fx4Var22222.R = z35Var.b;
                    fx4Var22222.l = ct7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    bxb.t(fx4Var22222, this.j);
                    this.p = vg3Var22222.d;
                } else {
                    long a6 = az6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = lv7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = lv7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = jhf.a(j17, a6);
                        if (a7 != -2147483647) {
                            gy2Var = new gy2(j18, j14 + lv7Var4.c, a7, hdf.b(xff.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            ct7Var2 = this.l;
                            vg3 vg3Var222222 = (vg3) sf4Var;
                            long j1022222 = vg3Var222222.d;
                            if (ct7Var2 != null) {
                            }
                            ngaVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = ngaVar2;
                            this.i.d(ngaVar2.h());
                            this.h.z1(this.s);
                            ct7Var3 = this.l;
                            if (ct7Var3 == null) {
                            }
                            ct7Var3 = this.m;
                            fx4 fx4Var222222 = new fx4();
                            fx4Var222222.r = lt7.n("audio/mpeg");
                            fx4Var222222.s = lt7.n(lv7Var.b);
                            fx4Var222222.t = TLObject.FLAG_12;
                            fx4Var222222.M = lv7Var.e;
                            fx4Var222222.O = lv7Var.d;
                            fx4Var222222.Q = z35Var.a;
                            fx4Var222222.R = z35Var.b;
                            fx4Var222222.l = ct7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            bxb.t(fx4Var222222, this.j);
                            this.p = vg3Var222222.d;
                        }
                    }
                    gy2Var = null;
                    ct7Var2 = this.l;
                    vg3 vg3Var2222222 = (vg3) sf4Var;
                    long j10222222 = vg3Var2222222.d;
                    if (ct7Var2 != null) {
                    }
                    ngaVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = ngaVar2;
                    this.i.d(ngaVar2.h());
                    this.h.z1(this.s);
                    ct7Var3 = this.l;
                    if (ct7Var3 == null) {
                    }
                    ct7Var3 = this.m;
                    fx4 fx4Var2222222 = new fx4();
                    fx4Var2222222.r = lt7.n("audio/mpeg");
                    fx4Var2222222.s = lt7.n(lv7Var.b);
                    fx4Var2222222.t = TLObject.FLAG_12;
                    fx4Var2222222.M = lv7Var.e;
                    fx4Var2222222.O = lv7Var.d;
                    fx4Var2222222.Q = z35Var.a;
                    fx4Var2222222.R = z35Var.b;
                    fx4Var2222222.l = ct7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    bxb.t(fx4Var2222222, this.j);
                    this.p = vg3Var2222222.d;
                }
            }
            if (yd8Var.c >= 40) {
                yd8Var.N(36);
                if (yd8Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    lv7Var = lv7Var2;
                    m = yd8Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (yd8Var.a() >= 24) {
                    }
                    long j132 = E;
                    az6 az6Var2 = new az6();
                    lv7 lv7Var32 = new lv7();
                    lv7Var32.a = lv7Var.a;
                    lv7Var32.b = lv7Var.b;
                    lv7Var32.c = lv7Var.c;
                    lv7Var32.d = lv7Var.d;
                    lv7Var32.e = lv7Var.e;
                    lv7Var32.f = lv7Var.f;
                    lv7Var32.g = lv7Var.g;
                    az6Var2.d = lv7Var32;
                    az6Var2.a = j132;
                    az6Var2.b = i8;
                    az6Var2.c = i7;
                    lv7 lv7Var42 = (lv7) az6Var2.d;
                    z35Var = z35Var3;
                    if (z35Var.a != -1) {
                    }
                    z35Var.a = i8;
                    z35Var.b = i7;
                    if (xu7Var != null) {
                    }
                    this.m = ct7Var;
                    vg3 vg3Var32 = (vg3) sf4Var;
                    long j142 = vg3Var32.d;
                    vg3Var32.i(lv7Var.c, z2);
                    long j152 = vg3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            lv7Var = lv7Var2;
            m = yd8Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (yd8Var.a() >= 24) {
            }
            long j1322 = E;
            az6 az6Var22 = new az6();
            lv7 lv7Var322 = new lv7();
            lv7Var322.a = lv7Var.a;
            lv7Var322.b = lv7Var.b;
            lv7Var322.c = lv7Var.c;
            lv7Var322.d = lv7Var.d;
            lv7Var322.e = lv7Var.e;
            lv7Var322.f = lv7Var.f;
            lv7Var322.g = lv7Var.g;
            az6Var22.d = lv7Var322;
            az6Var22.a = j1322;
            az6Var22.b = i8;
            az6Var22.c = i7;
            lv7 lv7Var422 = (lv7) az6Var22.d;
            z35Var = z35Var3;
            if (z35Var.a != -1) {
            }
            z35Var.a = i8;
            z35Var.b = i7;
            if (xu7Var != null) {
            }
            this.m = ct7Var;
            vg3 vg3Var322 = (vg3) sf4Var;
            long j1422 = vg3Var322.d;
            vg3Var322.i(lv7Var.c, z2);
            long j1522 = vg3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            z35Var = z35Var3;
            lv7Var = lv7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((vg3) sf4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((vg3) sf4Var).i(i21, false);
                    if (this.r != 0) {
                        ((vg3) sf4Var).f = i4;
                        vg3 vg3Var4 = (vg3) sf4Var;
                        if (i(vg3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                nga ngaVar3 = this.s;
                                if (ngaVar3 instanceof w16) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = z35Var.a;
                                        if (i22 != i && (i3 = z35Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / lv7Var.d) + this.n;
                                            if (ngaVar3.h() != j4) {
                                                nga ngaVar4 = this.s;
                                                ((w16) ngaVar4).d.c = j4;
                                                this.h.z1(ngaVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (ngaVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        yd8 yd8Var2 = this.c;
                        yd8Var2.N(i4);
                        int m4 = yd8Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (k2e.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            lv7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.d(vg3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.d(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = lv7Var.c;
                            this.r = i23;
                            long j24 = vg3Var4.d + i23;
                            this.q = j24;
                            nga ngaVar5 = this.s;
                            if (ngaVar5 instanceof w16) {
                                v16 v16Var = ((w16) ngaVar5).d;
                                long j25 = (((this.o + lv7Var.g) * j) / lv7Var.d) + j22;
                                re reVar = v16Var.b;
                                int i24 = reVar.b;
                                if (i24 == 0 || j25 - reVar.n0(i24 - 1) >= 100000) {
                                    v16Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    re reVar2 = v16Var.b;
                                    int i25 = reVar2.b;
                                    if (i25 != 0 && j26 - reVar2.n0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        vg3Var4.i(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(sf4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / lv7Var.d), 1, lv7Var.c, 0, null);
                            this.o += lv7Var.g;
                            this.r = 0;
                            i2 = 0;
                            i = -1;
                            if (i2 == i) {
                            }
                            return i2;
                        }
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    i = -1;
                    i2 = -1;
                    if (i2 == i) {
                    }
                    return i2;
                }
            }
        }
        i4 = 0;
        if (this.r != 0) {
        }
        f = this.j.f(sf4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        return j((vg3) sf4Var, true);
    }

    @Override // rf4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        nga ngaVar = this.s;
        if (ngaVar instanceof w16) {
            re reVar = ((w16) ngaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.h = tf4Var;
        llc m1 = tf4Var.m1(0, 1);
        this.i = m1;
        this.j = m1;
        this.h.Z();
    }

    public final gy2 g(vg3 vg3Var) {
        yd8 yd8Var = this.c;
        vg3Var.h(yd8Var.a, 0, 4, false);
        yd8Var.N(0);
        int m = yd8Var.m();
        lv7 lv7Var = this.d;
        lv7Var.a(m);
        return new gy2(vg3Var.c, vg3Var.d, lv7Var.f, lv7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        iga igaVar = this.s;
        if ((igaVar instanceof gy2) && ((fy2) igaVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            gy2 gy2Var = (gy2) this.s;
            this.s = new gy2(this.q, gy2Var.b, gy2Var.e, gy2Var.c, gy2Var.g, false, gy2Var.i);
            tf4 tf4Var = this.h;
            tf4Var.getClass();
            tf4Var.z1(this.s);
            llc llcVar = this.i;
            llcVar.getClass();
            llcVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.m() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(vg3 vg3Var) {
        nga ngaVar = this.s;
        if (ngaVar != null) {
            long a = ngaVar.a();
            if (a != -1) {
            }
        }
        try {
            return !vg3Var.h(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(vg3 vg3Var, boolean z) {
        int i;
        int i2;
        int a;
        vg3Var.f = 0;
        if (vg3Var.d == 0) {
            int i3 = this.a;
            ct7 P0 = this.f.P0(vg3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? dy5.c : null, 131072);
            this.l = P0;
            if (P0 != null) {
                this.e.b(P0);
            }
            i = (int) vg3Var.m();
            if (!z) {
                vg3Var.i(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(vg3Var)) {
                yd8 yd8Var = this.c;
                yd8Var.N(0);
                int m = yd8Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = k2e.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    vg3Var.a(a - 4, false);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        vg3Var.f = 0;
                        vg3Var.a(i + i6, false);
                    } else {
                        vg3Var.i(1, false);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                }
            } else if (i4 <= 0) {
                h();
                throw new EOFException();
            }
        }
        if (z) {
            vg3Var.i(i + i5, false);
        } else {
            vg3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }

    public vu7(int i) {
        this(i, -9223372036854775807L);
    }
}
