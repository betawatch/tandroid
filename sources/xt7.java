// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xt7 implements pe4 {
    public static final tr7 w = new tr7((byte) 1);
    public final int a;
    public final long b;
    public final jd8 c;
    public final nu7 d;
    public final x25 e;
    public final ah3 f;
    public final eu3 g;
    public re4 h;
    public rkc i;
    public rkc j;
    public int k;
    public es7 l;
    public es7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public xfa s;
    public boolean t;
    public boolean u;
    public long v;

    public xt7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new jd8(10);
        this.d = new nu7();
        this.e = new x25();
        this.n = -9223372036854775807L;
        this.f = new ah3((byte) 15);
        eu3 eu3Var = new eu3();
        this.g = eu3Var;
        this.j = eu3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (jz8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((s3c) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        x25 x25Var;
        nu7 nu7Var;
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
        zt7 zt7Var;
        boolean z2;
        es7 es7Var;
        int i9;
        xfa fx2Var;
        es7 es7Var2;
        xfa xfaVar;
        boolean z3;
        xfa xfaVar2;
        xfa fx2Var2;
        es7 es7Var3;
        cs7 cs7Var;
        cs7 cs7Var2;
        char c;
        long X;
        x25 x25Var2;
        int A;
        this.i.getClass();
        String str = ovc.a;
        int i10 = this.k;
        x25 x25Var3 = this.e;
        nu7 nu7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((tf3) qe4Var, false);
            } catch (EOFException unused) {
                x25Var = x25Var3;
                nu7Var = nu7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            jd8 jd8Var = new jd8(nu7Var2.c);
            j2 = 1;
            ((tf3) qe4Var).l(jd8Var.a, 0, nu7Var2.c, false);
            int i11 = nu7Var2.a & 1;
            byte b = nu7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (jd8Var.c >= i12 + 4) {
                jd8Var.N(i12);
                i6 = jd8Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        tf3 tf3Var = (tf3) qe4Var;
                        long j6 = tf3Var.c;
                        long j7 = tf3Var.d;
                        jd8Var.O(6);
                        long j8 = j7 + nu7Var2.c;
                        long m2 = j8 + jd8Var.m();
                        int m3 = jd8Var.m();
                        if (m3 <= 0) {
                            x25Var2 = x25Var3;
                            nu7Var = nu7Var2;
                        } else {
                            x25 x25Var4 = x25Var3;
                            long e0 = ovc.e0(nu7Var2.d, (m3 * nu7Var2.g) - 1);
                            int H = jd8Var.H();
                            int H2 = jd8Var.H();
                            int H3 = jd8Var.H();
                            jd8Var.O(2);
                            nu7Var = nu7Var2;
                            long j9 = j7 + nu7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                x25Var2 = x25Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = jd8Var.A();
                                    } else if (H3 == 2) {
                                        A = jd8Var.H();
                                    } else if (H3 == 3) {
                                        A = jd8Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = jd8Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    x25Var4 = x25Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = wz8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        v0e.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = wz8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        v0e.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    fx2Var = new nwc(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            tf3Var.h(nu7Var.c, false);
                            x25Var = x25Var2;
                            es7Var2 = this.l;
                            tf3 tf3Var2 = (tf3) qe4Var;
                            long j10 = tf3Var2.d;
                            if (es7Var2 != null) {
                            }
                            xfaVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = xfaVar2;
                            this.i.d(xfaVar2.h());
                            this.h.S1(this.s);
                            es7Var3 = this.l;
                            if (es7Var3 == null) {
                            }
                            es7Var3 = this.m;
                            dw4 dw4Var = new dw4();
                            dw4Var.r = ns7.n("audio/mpeg");
                            dw4Var.s = ns7.n(nu7Var.b);
                            dw4Var.t = TLObject.FLAG_12;
                            dw4Var.M = nu7Var.e;
                            dw4Var.O = nu7Var.d;
                            dw4Var.Q = x25Var.a;
                            dw4Var.R = x25Var.b;
                            dw4Var.l = es7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            cyb.t(dw4Var, this.j);
                            this.p = tf3Var2.d;
                        }
                        fx2Var = null;
                        tf3Var.h(nu7Var.c, false);
                        x25Var = x25Var2;
                        es7Var2 = this.l;
                        tf3 tf3Var22 = (tf3) qe4Var;
                        long j102 = tf3Var22.d;
                        if (es7Var2 != null) {
                        }
                        xfaVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = xfaVar2;
                        this.i.d(xfaVar2.h());
                        this.h.S1(this.s);
                        es7Var3 = this.l;
                        if (es7Var3 == null) {
                        }
                        es7Var3 = this.m;
                        dw4 dw4Var2 = new dw4();
                        dw4Var2.r = ns7.n("audio/mpeg");
                        dw4Var2.s = ns7.n(nu7Var.b);
                        dw4Var2.t = TLObject.FLAG_12;
                        dw4Var2.M = nu7Var.e;
                        dw4Var2.O = nu7Var.d;
                        dw4Var2.Q = x25Var.a;
                        dw4Var2.R = x25Var.b;
                        dw4Var2.l = es7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        cyb.t(dw4Var2, this.j);
                        this.p = tf3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((tf3) qe4Var).f = 0;
                        x25Var = x25Var3;
                        nu7Var = nu7Var2;
                        fx2Var = null;
                        es7Var2 = this.l;
                        tf3 tf3Var222 = (tf3) qe4Var;
                        long j1022 = tf3Var222.d;
                        if (es7Var2 != null) {
                            cs7[] cs7VarArr = es7Var2.a;
                            int length = cs7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    cs7Var = null;
                                    break;
                                }
                                cs7 cs7Var3 = cs7VarArr[i15];
                                if (ws7.class.isAssignableFrom(cs7Var3.getClass())) {
                                    cs7Var = (cs7) ws7.class.cast(cs7Var3);
                                }
                                cs7Var = null;
                                if (cs7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            ws7 ws7Var = (ws7) cs7Var;
                            if (ws7Var != null) {
                                int[] iArr = ws7Var.e;
                                cs7[] cs7VarArr2 = es7Var2.a;
                                int length2 = cs7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        cs7Var2 = null;
                                        break;
                                    }
                                    cs7 cs7Var4 = cs7VarArr2[i16];
                                    if (s3c.class.isAssignableFrom(cs7Var4.getClass())) {
                                        cs7Var2 = (cs7) s3c.class.cast(cs7Var4);
                                    }
                                    cs7Var2 = null;
                                    if (cs7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                s3c s3cVar = (s3c) cs7Var2;
                                if (s3cVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = ovc.X(Long.parseLong((String) s3cVar.c.get(0)));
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
                                    long j12 = j1022 + ws7Var.c + iArr[i19];
                                    j11 += ws7Var.d + ws7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                xfaVar = new xs7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (xfaVar == null) {
                                        if (fx2Var == null) {
                                            fx2Var = g(tf3Var222);
                                        }
                                        xfaVar = fx2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !xfaVar.c()) {
                                        fx2Var2 = new t06(xfaVar.h(), tf3Var222.d, xfaVar.a());
                                    } else if ((xfaVar instanceof fx2) || xfaVar.c() || (i1422 & 1) == 0) {
                                        xfaVar2 = xfaVar;
                                    } else {
                                        long h = xfaVar.h();
                                        long a = xfaVar.a() != -1 ? xfaVar.a() : tf3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            xfaVar2 = g(tf3Var222);
                                        } else {
                                            long b2 = xfaVar.b() != -1 ? xfaVar.b() : 0L;
                                            int a2 = dgf.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                xfaVar2 = g(tf3Var222);
                                            } else {
                                                fx2Var2 = new fx2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    xfaVar2 = fx2Var2;
                                } else {
                                    xfaVar2 = new wfa(-9223372036854775807L);
                                }
                                this.s = xfaVar2;
                                this.i.d(xfaVar2.h());
                                this.h.S1(this.s);
                                es7Var3 = this.l;
                                if (es7Var3 == null && (i1422 & 8) == 0) {
                                    es7 es7Var4 = this.m;
                                    if (es7Var4 != null) {
                                        es7Var3 = es7Var3.b(es7Var4);
                                    }
                                } else {
                                    es7Var3 = this.m;
                                }
                                dw4 dw4Var22 = new dw4();
                                dw4Var22.r = ns7.n("audio/mpeg");
                                dw4Var22.s = ns7.n(nu7Var.b);
                                dw4Var22.t = TLObject.FLAG_12;
                                dw4Var22.M = nu7Var.e;
                                dw4Var22.O = nu7Var.d;
                                dw4Var22.Q = x25Var.a;
                                dw4Var22.R = x25Var.b;
                                dw4Var22.l = es7Var3;
                                if (this.s.g() != -2147483647) {
                                    dw4Var22.i = this.s.g();
                                }
                                cyb.t(dw4Var22, this.j);
                                this.p = tf3Var222.d;
                            }
                        }
                        xfaVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = xfaVar2;
                        this.i.d(xfaVar2.h());
                        this.h.S1(this.s);
                        es7Var3 = this.l;
                        if (es7Var3 == null) {
                        }
                        es7Var3 = this.m;
                        dw4 dw4Var222 = new dw4();
                        dw4Var222.r = ns7.n("audio/mpeg");
                        dw4Var222.s = ns7.n(nu7Var.b);
                        dw4Var222.t = TLObject.FLAG_12;
                        dw4Var222.M = nu7Var.e;
                        dw4Var222.O = nu7Var.d;
                        dw4Var222.Q = x25Var.a;
                        dw4Var222.R = x25Var.b;
                        dw4Var222.l = es7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        cyb.t(dw4Var222, this.j);
                        this.p = tf3Var222.d;
                    }
                }
                nu7Var = nu7Var2;
                m = jd8Var.m();
                int E = (m & 1) != 0 ? jd8Var.E() : -1;
                long C = (m & 2) != 0 ? jd8Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = jd8Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    jd8Var.O(4);
                }
                if (jd8Var.a() >= 24) {
                    String y = jd8Var.y(9, StandardCharsets.UTF_8);
                    jd8Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(jd8Var.m());
                    int H4 = jd8Var.H();
                    int H5 = jd8Var.H();
                    yt7 a3 = yt7.a(H4);
                    yt7 a4 = yt7.a(H5);
                    zt7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new zt7(intBitsToFloat, a3, a4);
                    jd8Var.O(2);
                    int D = jd8Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    zt7Var = null;
                }
                long j13 = E;
                ey6 ey6Var = new ey6();
                nu7 nu7Var3 = new nu7();
                nu7Var3.a = nu7Var.a;
                nu7Var3.b = nu7Var.b;
                nu7Var3.c = nu7Var.c;
                nu7Var3.d = nu7Var.d;
                nu7Var3.e = nu7Var.e;
                nu7Var3.f = nu7Var.f;
                nu7Var3.g = nu7Var.g;
                ey6Var.d = nu7Var3;
                ey6Var.a = j13;
                ey6Var.b = i8;
                ey6Var.c = i7;
                nu7 nu7Var4 = (nu7) ey6Var.d;
                x25Var = x25Var3;
                if ((x25Var.a != -1 || x25Var.b == -1) && i8 != -1 && i7 != -1) {
                    x25Var.a = i8;
                    x25Var.b = i7;
                }
                if (zt7Var != null) {
                    z2 = false;
                    es7Var = new es7(zt7Var);
                } else {
                    z2 = false;
                    es7Var = null;
                }
                this.m = es7Var;
                tf3 tf3Var3 = (tf3) qe4Var;
                long j14 = tf3Var3.d;
                tf3Var3.h(nu7Var.c, z2);
                long j15 = tf3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = ey6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = wz8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            v0e.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        fx2Var = new cpd(j14, nu7Var4.c, a5, C, jArr);
                        es7Var2 = this.l;
                        tf3 tf3Var2222 = (tf3) qe4Var;
                        long j10222 = tf3Var2222.d;
                        if (es7Var2 != null) {
                        }
                        xfaVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = xfaVar2;
                        this.i.d(xfaVar2.h());
                        this.h.S1(this.s);
                        es7Var3 = this.l;
                        if (es7Var3 == null) {
                        }
                        es7Var3 = this.m;
                        dw4 dw4Var2222 = new dw4();
                        dw4Var2222.r = ns7.n("audio/mpeg");
                        dw4Var2222.s = ns7.n(nu7Var.b);
                        dw4Var2222.t = TLObject.FLAG_12;
                        dw4Var2222.M = nu7Var.e;
                        dw4Var2222.O = nu7Var.d;
                        dw4Var2222.Q = x25Var.a;
                        dw4Var2222.R = x25Var.b;
                        dw4Var2222.l = es7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        cyb.t(dw4Var2222, this.j);
                        this.p = tf3Var2222.d;
                    }
                    fx2Var = null;
                    es7Var2 = this.l;
                    tf3 tf3Var22222 = (tf3) qe4Var;
                    long j102222 = tf3Var22222.d;
                    if (es7Var2 != null) {
                    }
                    xfaVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = xfaVar2;
                    this.i.d(xfaVar2.h());
                    this.h.S1(this.s);
                    es7Var3 = this.l;
                    if (es7Var3 == null) {
                    }
                    es7Var3 = this.m;
                    dw4 dw4Var22222 = new dw4();
                    dw4Var22222.r = ns7.n("audio/mpeg");
                    dw4Var22222.s = ns7.n(nu7Var.b);
                    dw4Var22222.t = TLObject.FLAG_12;
                    dw4Var22222.M = nu7Var.e;
                    dw4Var22222.O = nu7Var.d;
                    dw4Var22222.Q = x25Var.a;
                    dw4Var22222.R = x25Var.b;
                    dw4Var22222.l = es7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    cyb.t(dw4Var22222, this.j);
                    this.p = tf3Var22222.d;
                } else {
                    long a6 = ey6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = nu7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = nu7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = dgf.a(j17, a6);
                        if (a7 != -2147483647) {
                            fx2Var = new fx2(j18, j14 + nu7Var4.c, a7, bcf.b(sef.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            es7Var2 = this.l;
                            tf3 tf3Var222222 = (tf3) qe4Var;
                            long j1022222 = tf3Var222222.d;
                            if (es7Var2 != null) {
                            }
                            xfaVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = xfaVar2;
                            this.i.d(xfaVar2.h());
                            this.h.S1(this.s);
                            es7Var3 = this.l;
                            if (es7Var3 == null) {
                            }
                            es7Var3 = this.m;
                            dw4 dw4Var222222 = new dw4();
                            dw4Var222222.r = ns7.n("audio/mpeg");
                            dw4Var222222.s = ns7.n(nu7Var.b);
                            dw4Var222222.t = TLObject.FLAG_12;
                            dw4Var222222.M = nu7Var.e;
                            dw4Var222222.O = nu7Var.d;
                            dw4Var222222.Q = x25Var.a;
                            dw4Var222222.R = x25Var.b;
                            dw4Var222222.l = es7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            cyb.t(dw4Var222222, this.j);
                            this.p = tf3Var222222.d;
                        }
                    }
                    fx2Var = null;
                    es7Var2 = this.l;
                    tf3 tf3Var2222222 = (tf3) qe4Var;
                    long j10222222 = tf3Var2222222.d;
                    if (es7Var2 != null) {
                    }
                    xfaVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = xfaVar2;
                    this.i.d(xfaVar2.h());
                    this.h.S1(this.s);
                    es7Var3 = this.l;
                    if (es7Var3 == null) {
                    }
                    es7Var3 = this.m;
                    dw4 dw4Var2222222 = new dw4();
                    dw4Var2222222.r = ns7.n("audio/mpeg");
                    dw4Var2222222.s = ns7.n(nu7Var.b);
                    dw4Var2222222.t = TLObject.FLAG_12;
                    dw4Var2222222.M = nu7Var.e;
                    dw4Var2222222.O = nu7Var.d;
                    dw4Var2222222.Q = x25Var.a;
                    dw4Var2222222.R = x25Var.b;
                    dw4Var2222222.l = es7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    cyb.t(dw4Var2222222, this.j);
                    this.p = tf3Var2222222.d;
                }
            }
            if (jd8Var.c >= 40) {
                jd8Var.N(36);
                if (jd8Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    nu7Var = nu7Var2;
                    m = jd8Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (jd8Var.a() >= 24) {
                    }
                    long j132 = E;
                    ey6 ey6Var2 = new ey6();
                    nu7 nu7Var32 = new nu7();
                    nu7Var32.a = nu7Var.a;
                    nu7Var32.b = nu7Var.b;
                    nu7Var32.c = nu7Var.c;
                    nu7Var32.d = nu7Var.d;
                    nu7Var32.e = nu7Var.e;
                    nu7Var32.f = nu7Var.f;
                    nu7Var32.g = nu7Var.g;
                    ey6Var2.d = nu7Var32;
                    ey6Var2.a = j132;
                    ey6Var2.b = i8;
                    ey6Var2.c = i7;
                    nu7 nu7Var42 = (nu7) ey6Var2.d;
                    x25Var = x25Var3;
                    if (x25Var.a != -1) {
                    }
                    x25Var.a = i8;
                    x25Var.b = i7;
                    if (zt7Var != null) {
                    }
                    this.m = es7Var;
                    tf3 tf3Var32 = (tf3) qe4Var;
                    long j142 = tf3Var32.d;
                    tf3Var32.h(nu7Var.c, z2);
                    long j152 = tf3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            nu7Var = nu7Var2;
            m = jd8Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (jd8Var.a() >= 24) {
            }
            long j1322 = E;
            ey6 ey6Var22 = new ey6();
            nu7 nu7Var322 = new nu7();
            nu7Var322.a = nu7Var.a;
            nu7Var322.b = nu7Var.b;
            nu7Var322.c = nu7Var.c;
            nu7Var322.d = nu7Var.d;
            nu7Var322.e = nu7Var.e;
            nu7Var322.f = nu7Var.f;
            nu7Var322.g = nu7Var.g;
            ey6Var22.d = nu7Var322;
            ey6Var22.a = j1322;
            ey6Var22.b = i8;
            ey6Var22.c = i7;
            nu7 nu7Var422 = (nu7) ey6Var22.d;
            x25Var = x25Var3;
            if (x25Var.a != -1) {
            }
            x25Var.a = i8;
            x25Var.b = i7;
            if (zt7Var != null) {
            }
            this.m = es7Var;
            tf3 tf3Var322 = (tf3) qe4Var;
            long j1422 = tf3Var322.d;
            tf3Var322.h(nu7Var.c, z2);
            long j1522 = tf3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            x25Var = x25Var3;
            nu7Var = nu7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((tf3) qe4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((tf3) qe4Var).h(i21, false);
                    if (this.r != 0) {
                        ((tf3) qe4Var).f = i4;
                        tf3 tf3Var4 = (tf3) qe4Var;
                        if (i(tf3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                xfa xfaVar3 = this.s;
                                if (xfaVar3 instanceof t06) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = x25Var.a;
                                        if (i22 != i && (i3 = x25Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / nu7Var.d) + this.n;
                                            if (xfaVar3.h() != j4) {
                                                xfa xfaVar4 = this.s;
                                                ((t06) xfaVar4).d.c = j4;
                                                this.h.S1(xfaVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (xfaVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        jd8 jd8Var2 = this.c;
                        jd8Var2.N(i4);
                        int m4 = jd8Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (e1e.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            nu7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.d(tf3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.d(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = nu7Var.c;
                            this.r = i23;
                            long j24 = tf3Var4.d + i23;
                            this.q = j24;
                            xfa xfaVar5 = this.s;
                            if (xfaVar5 instanceof t06) {
                                s06 s06Var = ((t06) xfaVar5).d;
                                long j25 = (((this.o + nu7Var.g) * j) / nu7Var.d) + j22;
                                rd rdVar = s06Var.b;
                                int i24 = rdVar.b;
                                if (i24 == 0 || j25 - rdVar.n0(i24 - 1) >= 100000) {
                                    s06Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    rd rdVar2 = s06Var.b;
                                    int i25 = rdVar2.b;
                                    if (i25 != 0 && j26 - rdVar2.n0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        tf3Var4.h(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(qe4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / nu7Var.d), 1, nu7Var.c, 0, null);
                            this.o += nu7Var.g;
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
        f = this.j.f(qe4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        return j((tf3) qe4Var, true);
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        xfa xfaVar = this.s;
        if (xfaVar instanceof t06) {
            rd rdVar = ((t06) xfaVar).d.b;
            int i = rdVar.b;
            if (i == 0 || j2 - rdVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.h = re4Var;
        rkc I1 = re4Var.I1(0, 1);
        this.i = I1;
        this.j = I1;
        this.h.E0();
    }

    public final fx2 g(tf3 tf3Var) {
        jd8 jd8Var = this.c;
        tf3Var.l(jd8Var.a, 0, 4, false);
        jd8Var.N(0);
        int m = jd8Var.m();
        nu7 nu7Var = this.d;
        nu7Var.a(m);
        return new fx2(tf3Var.c, tf3Var.d, nu7Var.f, nu7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof fx2) && ((ex2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            fx2 fx2Var = (fx2) this.s;
            this.s = new fx2(this.q, fx2Var.b, fx2Var.e, fx2Var.c, fx2Var.g, false, fx2Var.i);
            re4 re4Var = this.h;
            re4Var.getClass();
            re4Var.S1(this.s);
            rkc rkcVar = this.i;
            rkcVar.getClass();
            rkcVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.m() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(tf3 tf3Var) {
        xfa xfaVar = this.s;
        if (xfaVar != null) {
            long a = xfaVar.a();
            if (a != -1) {
            }
        }
        try {
            return !tf3Var.l(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(tf3 tf3Var, boolean z) {
        int i;
        int i2;
        int a;
        tf3Var.f = 0;
        if (tf3Var.d == 0) {
            int i3 = this.a;
            es7 J0 = this.f.J0(tf3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? ax5.c : null, 131072);
            this.l = J0;
            if (J0 != null) {
                this.e.b(J0);
            }
            i = (int) tf3Var.m();
            if (!z) {
                tf3Var.h(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(tf3Var)) {
                jd8 jd8Var = this.c;
                jd8Var.N(0);
                int m = jd8Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = e1e.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    tf3Var.a(a - 4, false);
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
                        tf3Var.f = 0;
                        tf3Var.a(i + i6, false);
                    } else {
                        tf3Var.h(1, false);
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
            tf3Var.h(i + i5, false);
        } else {
            tf3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }

    public xt7(int i) {
        this(i, -9223372036854775807L);
    }
}
