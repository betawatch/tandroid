// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vj7 implements h94 {
    public static final c17 w = new c17((byte) 22);
    public final int a;
    public final long b;
    public final n08 c;
    public final hk7 d;
    public final vv4 e;
    public final a54 f;
    public final wp3 g;
    public j94 h;
    public y4c i;
    public y4c j;
    public int k;
    public yh7 l;
    public yh7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public x1a s;
    public boolean t;
    public boolean u;
    public long v;

    public vj7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new n08(10);
        this.d = new hk7();
        this.e = new vv4();
        this.n = -9223372036854775807L;
        this.f = new a54((byte) 10);
        wp3 wp3Var = new wp3();
        this.g = wp3Var;
        this.j = wp3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (hm8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((kob) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        vv4 vv4Var;
        hk7 hk7Var;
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
        xj7 xj7Var;
        boolean z2;
        yh7 yh7Var;
        int i9;
        x1a pu2Var;
        yh7 yh7Var2;
        x1a x1aVar;
        boolean z3;
        x1a x1aVar2;
        x1a pu2Var2;
        yh7 yh7Var3;
        wh7 wh7Var;
        wh7 wh7Var2;
        char c;
        long T;
        vv4 vv4Var2;
        int A;
        this.i.getClass();
        String str = ifc.a;
        int i10 = this.k;
        vv4 vv4Var3 = this.e;
        hk7 hk7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((kc3) i94Var, false);
            } catch (EOFException unused) {
                vv4Var = vv4Var3;
                hk7Var = hk7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            n08 n08Var = new n08(hk7Var2.c);
            j2 = 1;
            ((kc3) i94Var).d(n08Var.a, 0, hk7Var2.c, false);
            int i11 = hk7Var2.a & 1;
            byte b = hk7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (n08Var.c >= i12 + 4) {
                n08Var.N(i12);
                i6 = n08Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        kc3 kc3Var = (kc3) i94Var;
                        long j6 = kc3Var.c;
                        long j7 = kc3Var.d;
                        n08Var.O(6);
                        long j8 = j7 + hk7Var2.c;
                        long m2 = j8 + n08Var.m();
                        int m3 = n08Var.m();
                        if (m3 <= 0) {
                            vv4Var2 = vv4Var3;
                            hk7Var = hk7Var2;
                        } else {
                            vv4 vv4Var4 = vv4Var3;
                            long Z = ifc.Z(hk7Var2.d, (m3 * hk7Var2.g) - 1);
                            int H = n08Var.H();
                            int H2 = n08Var.H();
                            int H3 = n08Var.H();
                            n08Var.O(2);
                            hk7Var = hk7Var2;
                            long j9 = j7 + hk7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                vv4Var2 = vv4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = n08Var.A();
                                    } else if (H3 == 2) {
                                        A = n08Var.H();
                                    } else if (H3 == 3) {
                                        A = n08Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = n08Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    vv4Var4 = vv4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = um8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        rid.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = um8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        rid.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    pu2Var = new ggc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            kc3Var.m(hk7Var.c, false);
                            vv4Var = vv4Var2;
                            yh7Var2 = this.l;
                            kc3 kc3Var2 = (kc3) i94Var;
                            long j10 = kc3Var2.d;
                            if (yh7Var2 != null) {
                            }
                            x1aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = x1aVar2;
                            this.i.d(x1aVar2.h());
                            this.h.m0(this.s);
                            yh7Var3 = this.l;
                            if (yh7Var3 == null) {
                            }
                            yh7Var3 = this.m;
                            mp4 mp4Var = new mp4();
                            mp4Var.r = hi7.n("audio/mpeg");
                            mp4Var.s = hi7.n(hk7Var.b);
                            mp4Var.t = TLObject.FLAG_12;
                            mp4Var.M = hk7Var.e;
                            mp4Var.O = hk7Var.d;
                            mp4Var.Q = vv4Var.a;
                            mp4Var.R = vv4Var.b;
                            mp4Var.l = yh7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            yqb.v(mp4Var, this.j);
                            this.p = kc3Var2.d;
                        }
                        pu2Var = null;
                        kc3Var.m(hk7Var.c, false);
                        vv4Var = vv4Var2;
                        yh7Var2 = this.l;
                        kc3 kc3Var22 = (kc3) i94Var;
                        long j102 = kc3Var22.d;
                        if (yh7Var2 != null) {
                        }
                        x1aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = x1aVar2;
                        this.i.d(x1aVar2.h());
                        this.h.m0(this.s);
                        yh7Var3 = this.l;
                        if (yh7Var3 == null) {
                        }
                        yh7Var3 = this.m;
                        mp4 mp4Var2 = new mp4();
                        mp4Var2.r = hi7.n("audio/mpeg");
                        mp4Var2.s = hi7.n(hk7Var.b);
                        mp4Var2.t = TLObject.FLAG_12;
                        mp4Var2.M = hk7Var.e;
                        mp4Var2.O = hk7Var.d;
                        mp4Var2.Q = vv4Var.a;
                        mp4Var2.R = vv4Var.b;
                        mp4Var2.l = yh7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        yqb.v(mp4Var2, this.j);
                        this.p = kc3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((kc3) i94Var).f = 0;
                        vv4Var = vv4Var3;
                        hk7Var = hk7Var2;
                        pu2Var = null;
                        yh7Var2 = this.l;
                        kc3 kc3Var222 = (kc3) i94Var;
                        long j1022 = kc3Var222.d;
                        if (yh7Var2 != null) {
                            wh7[] wh7VarArr = yh7Var2.a;
                            int length = wh7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    wh7Var = null;
                                    break;
                                }
                                wh7 wh7Var3 = wh7VarArr[i15];
                                if (qi7.class.isAssignableFrom(wh7Var3.getClass())) {
                                    wh7Var = (wh7) qi7.class.cast(wh7Var3);
                                }
                                wh7Var = null;
                                if (wh7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            qi7 qi7Var = (qi7) wh7Var;
                            if (qi7Var != null) {
                                int[] iArr = qi7Var.e;
                                wh7[] wh7VarArr2 = yh7Var2.a;
                                int length2 = wh7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        wh7Var2 = null;
                                        break;
                                    }
                                    wh7 wh7Var4 = wh7VarArr2[i16];
                                    if (kob.class.isAssignableFrom(wh7Var4.getClass())) {
                                        wh7Var2 = (wh7) kob.class.cast(wh7Var4);
                                    }
                                    wh7Var2 = null;
                                    if (wh7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                kob kobVar = (kob) wh7Var2;
                                if (kobVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = ifc.T(Long.parseLong((String) kobVar.c.get(0)));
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
                                    long j12 = j1022 + qi7Var.c + iArr[i19];
                                    j11 += qi7Var.d + qi7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                x1aVar = new ri7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (x1aVar == null) {
                                        if (pu2Var == null) {
                                            pu2Var = g(kc3Var222);
                                        }
                                        x1aVar = pu2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !x1aVar.c()) {
                                        pu2Var2 = new hr5(x1aVar.h(), kc3Var222.d, x1aVar.a());
                                    } else if ((x1aVar instanceof pu2) || x1aVar.c() || (i1422 & 1) == 0) {
                                        x1aVar2 = x1aVar;
                                    } else {
                                        long h = x1aVar.h();
                                        long a = x1aVar.a() != -1 ? x1aVar.a() : kc3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            x1aVar2 = g(kc3Var222);
                                        } else {
                                            long b2 = x1aVar.b() != -1 ? x1aVar.b() : 0L;
                                            int a2 = mxe.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                x1aVar2 = g(kc3Var222);
                                            } else {
                                                pu2Var2 = new pu2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    x1aVar2 = pu2Var2;
                                } else {
                                    x1aVar2 = new w1a(-9223372036854775807L);
                                }
                                this.s = x1aVar2;
                                this.i.d(x1aVar2.h());
                                this.h.m0(this.s);
                                yh7Var3 = this.l;
                                if (yh7Var3 == null && (i1422 & 8) == 0) {
                                    yh7 yh7Var4 = this.m;
                                    if (yh7Var4 != null) {
                                        yh7Var3 = yh7Var3.b(yh7Var4);
                                    }
                                } else {
                                    yh7Var3 = this.m;
                                }
                                mp4 mp4Var22 = new mp4();
                                mp4Var22.r = hi7.n("audio/mpeg");
                                mp4Var22.s = hi7.n(hk7Var.b);
                                mp4Var22.t = TLObject.FLAG_12;
                                mp4Var22.M = hk7Var.e;
                                mp4Var22.O = hk7Var.d;
                                mp4Var22.Q = vv4Var.a;
                                mp4Var22.R = vv4Var.b;
                                mp4Var22.l = yh7Var3;
                                if (this.s.g() != -2147483647) {
                                    mp4Var22.i = this.s.g();
                                }
                                yqb.v(mp4Var22, this.j);
                                this.p = kc3Var222.d;
                            }
                        }
                        x1aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = x1aVar2;
                        this.i.d(x1aVar2.h());
                        this.h.m0(this.s);
                        yh7Var3 = this.l;
                        if (yh7Var3 == null) {
                        }
                        yh7Var3 = this.m;
                        mp4 mp4Var222 = new mp4();
                        mp4Var222.r = hi7.n("audio/mpeg");
                        mp4Var222.s = hi7.n(hk7Var.b);
                        mp4Var222.t = TLObject.FLAG_12;
                        mp4Var222.M = hk7Var.e;
                        mp4Var222.O = hk7Var.d;
                        mp4Var222.Q = vv4Var.a;
                        mp4Var222.R = vv4Var.b;
                        mp4Var222.l = yh7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        yqb.v(mp4Var222, this.j);
                        this.p = kc3Var222.d;
                    }
                }
                hk7Var = hk7Var2;
                m = n08Var.m();
                int E = (m & 1) != 0 ? n08Var.E() : -1;
                long C = (m & 2) != 0 ? n08Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = n08Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    n08Var.O(4);
                }
                if (n08Var.a() >= 24) {
                    String y = n08Var.y(9, StandardCharsets.UTF_8);
                    n08Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(n08Var.m());
                    int H4 = n08Var.H();
                    int H5 = n08Var.H();
                    wj7 a3 = wj7.a(H4);
                    wj7 a4 = wj7.a(H5);
                    xj7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new xj7(intBitsToFloat, a3, a4);
                    n08Var.O(2);
                    int D = n08Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    xj7Var = null;
                }
                long j13 = E;
                on6 on6Var = new on6();
                hk7 hk7Var3 = new hk7();
                hk7Var3.a = hk7Var.a;
                hk7Var3.b = hk7Var.b;
                hk7Var3.c = hk7Var.c;
                hk7Var3.d = hk7Var.d;
                hk7Var3.e = hk7Var.e;
                hk7Var3.f = hk7Var.f;
                hk7Var3.g = hk7Var.g;
                on6Var.d = hk7Var3;
                on6Var.a = j13;
                on6Var.b = i8;
                on6Var.c = i7;
                hk7 hk7Var4 = (hk7) on6Var.d;
                vv4Var = vv4Var3;
                if ((vv4Var.a != -1 || vv4Var.b == -1) && i8 != -1 && i7 != -1) {
                    vv4Var.a = i8;
                    vv4Var.b = i7;
                }
                if (xj7Var != null) {
                    z2 = false;
                    yh7Var = new yh7(xj7Var);
                } else {
                    z2 = false;
                    yh7Var = null;
                }
                this.m = yh7Var;
                kc3 kc3Var3 = (kc3) i94Var;
                long j14 = kc3Var3.d;
                kc3Var3.m(hk7Var.c, z2);
                long j15 = kc3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = on6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = um8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            rid.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        pu2Var = new x6d(j14, hk7Var4.c, a5, C, jArr);
                        yh7Var2 = this.l;
                        kc3 kc3Var2222 = (kc3) i94Var;
                        long j10222 = kc3Var2222.d;
                        if (yh7Var2 != null) {
                        }
                        x1aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = x1aVar2;
                        this.i.d(x1aVar2.h());
                        this.h.m0(this.s);
                        yh7Var3 = this.l;
                        if (yh7Var3 == null) {
                        }
                        yh7Var3 = this.m;
                        mp4 mp4Var2222 = new mp4();
                        mp4Var2222.r = hi7.n("audio/mpeg");
                        mp4Var2222.s = hi7.n(hk7Var.b);
                        mp4Var2222.t = TLObject.FLAG_12;
                        mp4Var2222.M = hk7Var.e;
                        mp4Var2222.O = hk7Var.d;
                        mp4Var2222.Q = vv4Var.a;
                        mp4Var2222.R = vv4Var.b;
                        mp4Var2222.l = yh7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        yqb.v(mp4Var2222, this.j);
                        this.p = kc3Var2222.d;
                    }
                    pu2Var = null;
                    yh7Var2 = this.l;
                    kc3 kc3Var22222 = (kc3) i94Var;
                    long j102222 = kc3Var22222.d;
                    if (yh7Var2 != null) {
                    }
                    x1aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = x1aVar2;
                    this.i.d(x1aVar2.h());
                    this.h.m0(this.s);
                    yh7Var3 = this.l;
                    if (yh7Var3 == null) {
                    }
                    yh7Var3 = this.m;
                    mp4 mp4Var22222 = new mp4();
                    mp4Var22222.r = hi7.n("audio/mpeg");
                    mp4Var22222.s = hi7.n(hk7Var.b);
                    mp4Var22222.t = TLObject.FLAG_12;
                    mp4Var22222.M = hk7Var.e;
                    mp4Var22222.O = hk7Var.d;
                    mp4Var22222.Q = vv4Var.a;
                    mp4Var22222.R = vv4Var.b;
                    mp4Var22222.l = yh7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    yqb.v(mp4Var22222, this.j);
                    this.p = kc3Var22222.d;
                } else {
                    long a6 = on6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = hk7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = hk7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = mxe.a(j17, a6);
                        if (a7 != -2147483647) {
                            pu2Var = new pu2(j18, j14 + hk7Var4.c, a7, ite.b(cwe.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            yh7Var2 = this.l;
                            kc3 kc3Var222222 = (kc3) i94Var;
                            long j1022222 = kc3Var222222.d;
                            if (yh7Var2 != null) {
                            }
                            x1aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = x1aVar2;
                            this.i.d(x1aVar2.h());
                            this.h.m0(this.s);
                            yh7Var3 = this.l;
                            if (yh7Var3 == null) {
                            }
                            yh7Var3 = this.m;
                            mp4 mp4Var222222 = new mp4();
                            mp4Var222222.r = hi7.n("audio/mpeg");
                            mp4Var222222.s = hi7.n(hk7Var.b);
                            mp4Var222222.t = TLObject.FLAG_12;
                            mp4Var222222.M = hk7Var.e;
                            mp4Var222222.O = hk7Var.d;
                            mp4Var222222.Q = vv4Var.a;
                            mp4Var222222.R = vv4Var.b;
                            mp4Var222222.l = yh7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            yqb.v(mp4Var222222, this.j);
                            this.p = kc3Var222222.d;
                        }
                    }
                    pu2Var = null;
                    yh7Var2 = this.l;
                    kc3 kc3Var2222222 = (kc3) i94Var;
                    long j10222222 = kc3Var2222222.d;
                    if (yh7Var2 != null) {
                    }
                    x1aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = x1aVar2;
                    this.i.d(x1aVar2.h());
                    this.h.m0(this.s);
                    yh7Var3 = this.l;
                    if (yh7Var3 == null) {
                    }
                    yh7Var3 = this.m;
                    mp4 mp4Var2222222 = new mp4();
                    mp4Var2222222.r = hi7.n("audio/mpeg");
                    mp4Var2222222.s = hi7.n(hk7Var.b);
                    mp4Var2222222.t = TLObject.FLAG_12;
                    mp4Var2222222.M = hk7Var.e;
                    mp4Var2222222.O = hk7Var.d;
                    mp4Var2222222.Q = vv4Var.a;
                    mp4Var2222222.R = vv4Var.b;
                    mp4Var2222222.l = yh7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    yqb.v(mp4Var2222222, this.j);
                    this.p = kc3Var2222222.d;
                }
            }
            if (n08Var.c >= 40) {
                n08Var.N(36);
                if (n08Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    hk7Var = hk7Var2;
                    m = n08Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (n08Var.a() >= 24) {
                    }
                    long j132 = E;
                    on6 on6Var2 = new on6();
                    hk7 hk7Var32 = new hk7();
                    hk7Var32.a = hk7Var.a;
                    hk7Var32.b = hk7Var.b;
                    hk7Var32.c = hk7Var.c;
                    hk7Var32.d = hk7Var.d;
                    hk7Var32.e = hk7Var.e;
                    hk7Var32.f = hk7Var.f;
                    hk7Var32.g = hk7Var.g;
                    on6Var2.d = hk7Var32;
                    on6Var2.a = j132;
                    on6Var2.b = i8;
                    on6Var2.c = i7;
                    hk7 hk7Var42 = (hk7) on6Var2.d;
                    vv4Var = vv4Var3;
                    if (vv4Var.a != -1) {
                    }
                    vv4Var.a = i8;
                    vv4Var.b = i7;
                    if (xj7Var != null) {
                    }
                    this.m = yh7Var;
                    kc3 kc3Var32 = (kc3) i94Var;
                    long j142 = kc3Var32.d;
                    kc3Var32.m(hk7Var.c, z2);
                    long j152 = kc3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            hk7Var = hk7Var2;
            m = n08Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (n08Var.a() >= 24) {
            }
            long j1322 = E;
            on6 on6Var22 = new on6();
            hk7 hk7Var322 = new hk7();
            hk7Var322.a = hk7Var.a;
            hk7Var322.b = hk7Var.b;
            hk7Var322.c = hk7Var.c;
            hk7Var322.d = hk7Var.d;
            hk7Var322.e = hk7Var.e;
            hk7Var322.f = hk7Var.f;
            hk7Var322.g = hk7Var.g;
            on6Var22.d = hk7Var322;
            on6Var22.a = j1322;
            on6Var22.b = i8;
            on6Var22.c = i7;
            hk7 hk7Var422 = (hk7) on6Var22.d;
            vv4Var = vv4Var3;
            if (vv4Var.a != -1) {
            }
            vv4Var.a = i8;
            vv4Var.b = i7;
            if (xj7Var != null) {
            }
            this.m = yh7Var;
            kc3 kc3Var322 = (kc3) i94Var;
            long j1422 = kc3Var322.d;
            kc3Var322.m(hk7Var.c, z2);
            long j1522 = kc3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            vv4Var = vv4Var3;
            hk7Var = hk7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((kc3) i94Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((kc3) i94Var).m(i21, false);
                    if (this.r != 0) {
                        ((kc3) i94Var).f = i4;
                        kc3 kc3Var4 = (kc3) i94Var;
                        if (i(kc3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                x1a x1aVar3 = this.s;
                                if (x1aVar3 instanceof hr5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = vv4Var.a;
                                        if (i22 != i && (i3 = vv4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / hk7Var.d) + this.n;
                                            if (x1aVar3.h() != j4) {
                                                x1a x1aVar4 = this.s;
                                                ((hr5) x1aVar4).d.c = j4;
                                                this.h.m0(x1aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (x1aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        n08 n08Var2 = this.c;
                        n08Var2.N(i4);
                        int m4 = n08Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (yid.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            hk7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(kc3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = hk7Var.c;
                            this.r = i23;
                            long j24 = kc3Var4.d + i23;
                            this.q = j24;
                            x1a x1aVar5 = this.s;
                            if (x1aVar5 instanceof hr5) {
                                gr5 gr5Var = ((hr5) x1aVar5).d;
                                long j25 = (((this.o + hk7Var.g) * j) / hk7Var.d) + j22;
                                ee eeVar = gr5Var.b;
                                int i24 = eeVar.b;
                                if (i24 == 0 || j25 - eeVar.h0(i24 - 1) >= 100000) {
                                    gr5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    ee eeVar2 = gr5Var.b;
                                    int i25 = eeVar2.b;
                                    if (i25 != 0 && j26 - eeVar2.h0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        kc3Var4.m(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(i94Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / hk7Var.d), 1, hk7Var.c, 0, null);
                            this.o += hk7Var.g;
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
        f = this.j.f(i94Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        return j((kc3) i94Var, true);
    }

    @Override // h94
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        x1a x1aVar = this.s;
        if (x1aVar instanceof hr5) {
            ee eeVar = ((hr5) x1aVar).d.b;
            int i = eeVar.b;
            if (i == 0 || j2 - eeVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.h = j94Var;
        y4c e0 = j94Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final pu2 g(kc3 kc3Var) {
        n08 n08Var = this.c;
        kc3Var.d(n08Var.a, 0, 4, false);
        n08Var.N(0);
        int m = n08Var.m();
        hk7 hk7Var = this.d;
        hk7Var.a(m);
        return new pu2(kc3Var.c, kc3Var.d, hk7Var.f, hk7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        s1a s1aVar = this.s;
        if ((s1aVar instanceof pu2) && ((ou2) s1aVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            pu2 pu2Var = (pu2) this.s;
            this.s = new pu2(this.q, pu2Var.b, pu2Var.e, pu2Var.c, pu2Var.g, false, pu2Var.i);
            j94 j94Var = this.h;
            j94Var.getClass();
            j94Var.m0(this.s);
            y4c y4cVar = this.i;
            y4cVar.getClass();
            y4cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(kc3 kc3Var) {
        x1a x1aVar = this.s;
        if (x1aVar != null) {
            long a = x1aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !kc3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(kc3 kc3Var, boolean z) {
        int i;
        int i2;
        int a;
        kc3Var.f = 0;
        if (kc3Var.d == 0) {
            int i3 = this.a;
            yh7 U = this.f.U(kc3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? pn5.c : null, 131072);
            this.l = U;
            if (U != null) {
                this.e.b(U);
            }
            i = (int) kc3Var.e();
            if (!z) {
                kc3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(kc3Var)) {
                n08 n08Var = this.c;
                n08Var.N(0);
                int m = n08Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = yid.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    kc3Var.a(a - 4, false);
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
                        kc3Var.f = 0;
                        kc3Var.a(i + i6, false);
                    } else {
                        kc3Var.m(1, false);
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
            kc3Var.m(i + i5, false);
        } else {
            kc3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }

    public vj7(int i) {
        this(i, -9223372036854775807L);
    }
}
