// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yn7 implements ma4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public oa4 F;
    public xn7[] G;
    public long[][] H;
    public int I;
    public final dnb a;
    public final int b;
    public final boolean c;
    public final z58 d;
    public final z58 e;
    public final z58 f;
    public final z58 g;
    public final ArrayDeque h;
    public final d7a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public mh9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public z58 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public yn7(dnb dnbVar, int i) {
        this.a = dnbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        au5 au5Var = cu5.b;
        this.m = mh9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new d7a();
        this.j = new ArrayList();
        this.g = new z58(16);
        this.h = new ArrayDeque();
        this.d = new z58(yod.a);
        this.e = new z58(6);
        this.f = new z58();
        this.s = -1;
        this.F = oa4.v;
        this.G = new xn7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof dl1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw c68.d("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x04ac, code lost:
    
        if ((r14 & 32) != 0) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x04bd, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x04bb, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x04b9, code lost:
    
        if ((r14 & 128) != 0) goto L225;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06df  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        long j;
        boolean equals;
        char c;
        int i;
        int i2;
        int i3;
        long j2;
        long j3;
        long position;
        long j4;
        z58 z58Var;
        char c2;
        char c3;
        xn7[] xn7VarArr;
        int i4;
        boolean z;
        vl7 vl7Var;
        boolean z2;
        boolean z3;
        un7 un7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                z58 z58Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = na4Var.getPosition() + j5;
                        z58 z58Var3 = this.r;
                        if (z58Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                e31Var.a = na4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    e31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                na4Var.m((int) j5);
                            }
                        } else {
                            na4Var.readFully(z58Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                z58Var3.N(8);
                                int i7 = z58Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    z58Var3.O(4);
                                    while (true) {
                                        if (z58Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = z58Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((un7) arrayDeque.peek()).f.add(new vn7(this.o, z58Var3));
                            }
                        }
                        z2 = false;
                        g(position2);
                        i3 = 1;
                        if (this.y) {
                        }
                        if (z3) {
                            break;
                            break;
                        }
                        continue;
                    } else {
                        if (b == 2) {
                            long position3 = na4Var.getPosition();
                            int i8 = this.s;
                            if (i8 == -1) {
                                long j6 = Long.MAX_VALUE;
                                boolean z5 = true;
                                boolean z6 = true;
                                int i9 = 0;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                long j7 = Long.MAX_VALUE;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                long j10 = Long.MAX_VALUE;
                                while (true) {
                                    xn7[] xn7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= xn7VarArr2.length) {
                                        break;
                                    }
                                    xn7 xn7Var = xn7VarArr2[i9];
                                    int i13 = xn7Var.g;
                                    kac kacVar = xn7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == kacVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = kacVar.f[i13];
                                        if (xn7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (xn7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = kacVar.c[i13];
                                        long[][] jArr = this.H;
                                        jArr.getClass();
                                        long j13 = jArr[i9][i13];
                                        long j14 = j12 - j;
                                        boolean z8 = j14 < 0 || j14 >= 262144;
                                        if ((z8 || !z6) && (z8 != z6 || j14 >= j10)) {
                                            i12 = i15;
                                        } else {
                                            z6 = z8;
                                            j10 = j14;
                                            j8 = j13;
                                            i12 = i9;
                                        }
                                        if (j13 < j9) {
                                            z5 = z8;
                                            i11 = i9;
                                            j9 = j13;
                                        } else {
                                            z5 = z7;
                                            i11 = i14;
                                        }
                                    }
                                    i9++;
                                    position3 = j;
                                }
                                i8 = (j6 == Long.MAX_VALUE || i10 == -1 || j7 > j6) ? (j9 == Long.MAX_VALUE || !z5 || j8 < j9 + 524288) ? i12 : i11 : i10;
                                this.s = i8;
                                if (i8 == -1) {
                                    return -1;
                                }
                            } else {
                                j = position3;
                            }
                            xn7 xn7Var2 = this.G[i8];
                            jac jacVar = xn7Var2.c;
                            kac kacVar2 = xn7Var2.b;
                            bac bacVar = xn7Var2.a;
                            int i16 = xn7Var2.g;
                            long[] jArr2 = kacVar2.c;
                            int[] iArr = kacVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            sec secVar = xn7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                e31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = bacVar.h;
                            int i18 = bacVar.k;
                            ur4 ur4Var = bacVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            na4Var.m((int) j16);
                            String str = ur4Var.t;
                            String str2 = ur4Var.t;
                            boolean equals2 = Objects.equals(str, "video/avc");
                            int i19 = this.b;
                            if (!equals2) {
                                if (!Objects.equals(str, "video/hevc")) {
                                    equals = Objects.equals(str, "video/apv");
                                }
                            }
                            if (equals) {
                                c = 1;
                            } else {
                                c = 1;
                                this.w = true;
                            }
                            if (i18 == 0) {
                                ur4 ur4Var2 = xn7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        qq7.b(i17, z58Var2);
                                        jacVar.e(7, z58Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (ur4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            z58Var2.K(4);
                                            na4Var.b(0, 4, z58Var2.a);
                                            na4Var.i();
                                            co7 co7Var = new co7();
                                            if (co7Var.a(z58Var2.m()) && !Objects.equals(ur4Var2.t, co7Var.b)) {
                                                tr4 a = ur4Var2.a();
                                                String str3 = co7Var.b;
                                                str3.getClass();
                                                a.s = gm7.n(str3);
                                                ur4Var2 = new ur4(a);
                                            }
                                            jacVar.g(ur4Var2);
                                            xn7Var2.h = null;
                                        } else if (xcd.e(str2)) {
                                            jacVar.g(xcd.h(na4Var, i17, ur4Var2));
                                            xn7Var2.h = null;
                                        }
                                    }
                                    if (secVar != null) {
                                        secVar.c(na4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = jacVar.f(na4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                z58 z58Var4 = this.e;
                                byte[] bArr = z58Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || yod.e(ur4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = yod.e(ur4Var);
                                            i = i18 + i2;
                                        }
                                        na4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        z58Var4.N(0);
                                        int m = z58Var4.m();
                                        if (m < 0) {
                                            throw c68.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        z58 z58Var5 = this.d;
                                        z58Var5.N(0);
                                        jacVar.e(4, z58Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            jacVar.e(i2, z58Var4);
                                            this.u += i2;
                                            if (yod.d(bArr, i2, ur4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = jacVar.f(na4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = kacVar2.f[i16];
                            int i24 = kacVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (secVar != null) {
                                secVar.b(jacVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == kacVar2.b) {
                                    secVar.a(jacVar, null);
                                }
                            } else {
                                jacVar.a(j17, i25, i23, 0, null);
                            }
                            xn7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                bqb.b();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            kac kacVar3 = (kac) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = kacVar3.b;
                            long[] jArr3 = kacVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = kacVar3.c[i27];
                                if (na4Var.getPosition() != j18) {
                                    e31Var.a = j18;
                                    return 1;
                                }
                                int i29 = kacVar3.d[this.D];
                                z58Var2.K(i29);
                                na4Var.readFully(z58Var2.a, 0, i29);
                                String y = z58Var2.y(Math.min(z58Var2.H(), z58Var2.a()), StandardCharsets.UTF_8);
                                long i0 = wkc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new fl1(i0, i30 < kacVar3.b ? wkc.i0(jArr3[i30]) : wkc.i0(kacVar3.i), false, new p46(null, y)));
                                this.D++;
                                return 0;
                            }
                            xn7[] xn7VarArr3 = this.G;
                            int length = xn7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                xn7 xn7Var3 = xn7VarArr3[i31];
                                if (xn7Var3.a.l == kacVar3.a.a) {
                                    ur4 ur4Var3 = xn7Var3.h;
                                    ur4Var3.getClass();
                                    xl7 xl7Var = ur4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (xl7Var != null) {
                                        z = z4;
                                        zt5 p = cu5.p();
                                        vl7[] vl7VarArr = xl7Var.a;
                                        int length2 = vl7VarArr.length;
                                        while (i5 < length2) {
                                            vl7 vl7Var2 = vl7VarArr[i5];
                                            xn7[] xn7VarArr4 = xn7VarArr3;
                                            int i32 = length;
                                            if (vl7.class.isAssignableFrom(vl7Var2.getClass())) {
                                                vl7Var = (vl7) vl7.class.cast(vl7Var2);
                                            }
                                            vl7Var = null;
                                            if (vl7Var != null) {
                                                p.c(vl7Var);
                                            }
                                            i5++;
                                            xn7VarArr3 = xn7VarArr4;
                                            length = i32;
                                        }
                                        xn7VarArr = xn7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        xn7VarArr = xn7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    tr4 a2 = ur4Var3.a();
                                    a2.l = new xl7(arrayList3);
                                    ur4 ur4Var4 = new ur4(a2);
                                    String str4 = ur4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || xcd.e(str4)) {
                                        xn7Var3.h = ur4Var4;
                                    } else {
                                        xn7Var3.c.g(ur4Var4);
                                        xn7Var3.h = null;
                                    }
                                } else {
                                    xn7VarArr = xn7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                xn7VarArr3 = xn7VarArr;
                                length = i4;
                                z4 = z;
                                i5 = 0;
                            }
                            this.C++;
                            this.D = 0;
                            arrayList2.clear();
                            if (this.C == arrayList.size()) {
                                this.n = (byte) 2;
                            }
                            return 0;
                        }
                        d7a d7aVar = this.i;
                        ArrayList arrayList4 = d7aVar.a;
                        byte b2 = d7aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = na4Var.getLength();
                                    int i33 = d7aVar.c - 20;
                                    z58 z58Var6 = new z58(i33);
                                    na4Var.readFully(z58Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        z58Var6.O(2);
                                        short q = z58Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            z58Var = z58Var6;
                                            arrayList4.add(new c7a((length3 - d7aVar.c) - z58Var6.o(), z58Var.o()));
                                        } else {
                                            z58Var6.O(8);
                                            z58Var = z58Var6;
                                        }
                                        i34++;
                                        z58Var6 = z58Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        e31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        d7aVar.b = (byte) 3;
                                        j4 = ((c7a) arrayList4.get(0)).a;
                                        e31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        bqb.b();
                                        return 0;
                                    }
                                    long position4 = na4Var.getPosition();
                                    int length4 = (int) ((na4Var.getLength() - na4Var.getPosition()) - d7aVar.c);
                                    z58 z58Var7 = new z58(length4);
                                    na4Var.readFully(z58Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        c7a c7aVar = (c7a) arrayList4.get(i35);
                                        z58Var7.N((int) (c7aVar.a - position4));
                                        z58Var7.O(i6);
                                        int o = z58Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = z58Var7.y(o, charset);
                                        switch (y2.hashCode()) {
                                            case -1711564334:
                                                if (y2.equals("SlowMotion_Data")) {
                                                    c2 = 0;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1332107749:
                                                if (y2.equals("Super_SlowMotion_Edit_Data")) {
                                                    c2 = 1;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1251387154:
                                                if (y2.equals("Super_SlowMotion_Data")) {
                                                    c2 = 2;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -830665521:
                                                if (y2.equals("Super_SlowMotion_Deflickering_On")) {
                                                    c2 = 3;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1760745220:
                                                if (y2.equals("Super_SlowMotion_BGM")) {
                                                    c2 = 4;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            default:
                                                c2 = 65535;
                                                break;
                                        }
                                        switch (c2) {
                                            case 0:
                                                c3 = 2192;
                                                break;
                                            case 1:
                                                c3 = 2819;
                                                break;
                                            case 2:
                                                c3 = 2816;
                                                break;
                                            case 3:
                                                c3 = 2820;
                                                break;
                                            case 4:
                                                c3 = 2817;
                                                break;
                                            default:
                                                throw c68.a("Invalid SEF name", null);
                                        }
                                        int i36 = c7aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List O = d7a.e.O(z58Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < O.size(); i37++) {
                                                List O2 = d7a.d.O((CharSequence) O.get(i37));
                                                if (O2.size() != 3) {
                                                    throw c68.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new wva(Long.parseLong((String) O2.get(0)), 1 << (Integer.parseInt((String) O2.get(2)) - 1), Long.parseLong((String) O2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw c68.a(null, e);
                                                }
                                            }
                                            this.j.add(new xva(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            bqb.b();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    e31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                z58 z58Var8 = new z58(8);
                                na4Var.readFully(z58Var8.a, 0, 8);
                                d7aVar.c = z58Var8.o() + 8;
                                if (z58Var8.m() != 1397048916) {
                                    e31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = na4Var.getPosition() - (d7aVar.c - 12);
                                    e31Var.a = position;
                                    d7aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = na4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            e31Var.a = j19;
                            i3 = 1;
                            d7aVar.b = (byte) 1;
                            j2 = j19;
                            j3 = 0;
                        }
                        if (j2 == j3) {
                            this.n = (byte) 0;
                            this.q = 0;
                            return i3;
                        }
                    }
                } else {
                    int i38 = this.q;
                    z58 z58Var9 = this.g;
                    if (i38 == 0) {
                        if (!na4Var.c(z58Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        z58Var9.N(0);
                        this.p = z58Var9.C();
                        this.o = z58Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        na4Var.readFully(z58Var9.a, 8, 8);
                        this.q += 8;
                        this.p = z58Var9.G();
                    } else if (j20 == 0) {
                        long length6 = na4Var.getLength();
                        if (length6 == -1 && (un7Var = (un7) arrayDeque.peek()) != null) {
                            length6 = un7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - na4Var.getPosition()) + this.q;
                        }
                    }
                    long j21 = this.p;
                    int i39 = this.q;
                    long j22 = i39;
                    if (j21 < j22) {
                        if (this.o != 1718773093 || i39 != 8) {
                            break;
                        }
                        this.p = j22;
                    }
                    int i40 = this.o;
                    if (i40 == 1836019574 || i40 == 1953653099 || i40 == 1835297121 || i40 == 1835626086 || i40 == 1937007212 || i40 == 1701082227 || i40 == 1835365473 || i40 == 1635284069 || i40 == 1953654118) {
                        long position5 = na4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            z58Var2.K(8);
                            na4Var.b(0, 8, z58Var2.a);
                            i01.a(z58Var2);
                            na4Var.m(z58Var2.b);
                            na4Var.i();
                        }
                        arrayDeque.push(new un7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        p5f.p(i39 == 8);
                        p5f.p(this.p <= 2147483647L);
                        z58 z58Var10 = new z58((int) this.p);
                        System.arraycopy(z58Var9.a, 0, z58Var10.a, 0, 8);
                        this.r = z58Var10;
                        this.n = (byte) 1;
                    } else {
                        this.r = null;
                        this.n = (byte) 1;
                    }
                }
            }
        }
        return -1;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        mh9 mh9Var;
        ewa a = yqd.a(na4Var, false);
        if (a != null) {
            mh9Var = cu5.u(a);
        } else {
            au5 au5Var = cu5.b;
            mh9Var = mh9.e;
        }
        this.m = mh9Var;
        return a == null;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = (byte) 0;
                this.q = 0;
                return;
            } else {
                d7a d7aVar = this.i;
                d7aVar.a.clear();
                d7aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (xn7 xn7Var : this.G) {
            kac kacVar = xn7Var.b;
            int a = kacVar.a(j2);
            if (a == -1) {
                a = kacVar.b(j2);
            }
            xn7Var.g = a;
            sec secVar = xn7Var.d;
            if (secVar != null) {
                secVar.b = false;
                secVar.c = 0;
            }
        }
    }

    @Override // ma4
    public final List e() {
        return this.m;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        if ((this.b & 16) == 0) {
            oa4Var = new hl4(oa4Var, this.a);
        }
        this.F = oa4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((ur6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((ur6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((ur6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j) {
        int i;
        ArrayList arrayList;
        xl7 xl7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        xl7 xl7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        xl7 xl7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        xn7 xn7Var;
        long j2;
        int i4;
        xl7 xl7Var4;
        ur4 ur4Var;
        int i5;
        int i6;
        xn7 xn7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        vl7 vl7Var;
        vl7 vl7Var2;
        vl7 vl7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((un7) arrayDeque2.peek()).e != j) {
                break;
            }
            un7 un7Var = (un7) arrayDeque2.pop();
            if (un7Var.b == 1836019574) {
                un7 u = un7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    xl7Var = i01.f(u);
                    if (this.A) {
                        xl7Var.getClass();
                        vl7[] vl7VarArr = xl7Var.a;
                        int length = vl7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                vl7Var2 = null;
                                break;
                            }
                            vl7 vl7Var4 = vl7VarArr[i13];
                            if (ur6.class.isAssignableFrom(vl7Var4.getClass())) {
                                vl7Var2 = (vl7) ur6.class.cast(vl7Var4);
                            }
                            vl7Var2 = null;
                            if (vl7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        ur6 ur6Var = (ur6) vl7Var2;
                        if (ur6Var != null && ur6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = vl7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                vl7Var3 = null;
                                break;
                            }
                            vl7 vl7Var5 = vl7VarArr[i14];
                            if (ur6.class.isAssignableFrom(vl7Var5.getClass())) {
                                vl7Var3 = (vl7) ur6.class.cast(vl7Var5);
                            }
                            vl7Var3 = null;
                            if (vl7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        ur6 ur6Var2 = (ur6) vl7Var3;
                        ur6Var2.getClass();
                        ArrayList d = ur6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = bh4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (xl7Var != null && (i12 & 64) != 0) {
                            vl7[] vl7VarArr2 = xl7Var.a;
                            int length3 = vl7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    vl7Var = null;
                                    break;
                                }
                                vl7 vl7Var6 = vl7VarArr2[i16];
                                if (ur6.class.isAssignableFrom(vl7Var6.getClass())) {
                                    vl7Var = (vl7) ur6.class.cast(vl7Var6);
                                }
                                vl7Var = null;
                                if (vl7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            ur6 ur6Var3 = (ur6) vl7Var;
                            if (ur6Var3 != null) {
                                long G = new z58(ur6Var3.b).G();
                                if (G > 0) {
                                    this.z = G;
                                    this.y = true;
                                    arrayDeque = arrayDeque2;
                                    arrayList2 = arrayList7;
                                    z = z3;
                                    arrayDeque.clear();
                                    this.B = true;
                                    if (!this.y && !z) {
                                        this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = arrayList6;
                } else {
                    i = 0;
                    arrayList = arrayList6;
                    xl7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                fy4 fy4Var = new fy4();
                vn7 v = un7Var.v(1969517665);
                if (v != null) {
                    xl7Var2 = i01.k(v, (i12 & 512) != 0 ? 1 : i);
                    fy4Var.b(xl7Var2);
                } else {
                    xl7Var2 = null;
                }
                vn7 v2 = un7Var.v(1836476516);
                v2.getClass();
                vl7[] vl7VarArr3 = new vl7[1];
                vl7VarArr3[i] = i01.g(v2.e);
                xl7 xl7Var5 = new xl7(vl7VarArr3);
                if ((i12 & 1) != 0) {
                    i2 = i12;
                    z2 = 1;
                } else {
                    i2 = i12;
                    z2 = i;
                }
                int i17 = i2;
                ArrayList arrayList9 = arrayList7;
                z = z3;
                arrayDeque = arrayDeque2;
                ArrayList j4 = i01.j(un7Var, fy4Var, -9223372036854775807L, null, z2, z4, new nu4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    p5f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    kac kacVar = (kac) obj;
                    int i19 = kacVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(kacVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    kac kacVar2 = (kac) obj2;
                    if (arrayList10.contains(Integer.valueOf(kacVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(kacVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = m3f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    kac kacVar3 = (kac) j4.get(i22);
                    xl7 xl7Var6 = xl7Var2;
                    int i24 = kacVar3.b;
                    long[] jArr2 = kacVar3.f;
                    ArrayList arrayList11 = j4;
                    bac bacVar = kacVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        xl7Var3 = xl7Var5;
                    } else {
                        str = a;
                        boolean z6 = bacVar.m;
                        ur4 ur4Var2 = bacVar.g;
                        xl7Var3 = xl7Var5;
                        int i25 = bacVar.l;
                        arrayList3 = arrayList8;
                        int i26 = bacVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            jac m0 = this.F.m0(i23, i26);
                            xn7 xn7Var3 = new xn7(bacVar, kacVar3, m0);
                            fy4 fy4Var2 = fy4Var;
                            long j6 = bacVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = kacVar3.i;
                            }
                            m0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = ur4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = kacVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            tr4 a2 = ur4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = ur4Var2.f;
                                if ((i17 & 8) != 0) {
                                    i30 |= i21 == -1 ? 1 : 2;
                                }
                                int i31 = i30;
                                if (this.A) {
                                    i11 = i31 | 32768;
                                    arrayList4 = arrayList;
                                    a2.h = ((Integer) arrayList.get(i22)).intValue();
                                } else {
                                    arrayList4 = arrayList;
                                    i11 = i31;
                                }
                                a2.f = i11;
                            } else {
                                arrayList4 = arrayList;
                            }
                            int[] iArr = kacVar3.h;
                            boolean z7 = kacVar3.j;
                            if (!gm7.m(ur4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                xn7Var = xn7Var3;
                            } else {
                                int min = Math.min(z7 ? kacVar3.b : iArr.length, 20);
                                p5f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                xn7Var = xn7Var3;
                                long min2 = Math.min(j6, 10000000L);
                                int i32 = i;
                                int i33 = i32;
                                int i34 = -1;
                                while (i32 < min) {
                                    int i35 = z7 ? i32 : iArr[i32];
                                    long j7 = jArr2[i35];
                                    if (j7 > min2) {
                                        break;
                                    }
                                    if (j7 >= 0) {
                                        i10 = min;
                                        int i36 = kacVar3.d[i35];
                                        if (i36 > i33) {
                                            i33 = i36;
                                            i34 = i35;
                                        }
                                    } else {
                                        i10 = min;
                                    }
                                    i32++;
                                    min = i10;
                                }
                                if (i34 != -1) {
                                    j2 = jArr2[i34];
                                    if (j2 == -9223372036854775807L) {
                                        zzb zzbVar = new zzb(j2);
                                        i4 = 1;
                                        vl7[] vl7VarArr4 = new vl7[1];
                                        vl7VarArr4[i] = zzbVar;
                                        xl7Var4 = new xl7(vl7VarArr4);
                                    } else {
                                        i4 = 1;
                                        xl7Var4 = null;
                                    }
                                    fy4Var = fy4Var2;
                                    if (i26 == i4 && (i8 = fy4Var.a) != -1 && (i9 = fy4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    xl7 xl7Var7 = ur4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    xl7[] xl7VarArr = new xl7[4];
                                    xl7VarArr[i] = !arrayList13.isEmpty() ? null : new xl7(arrayList13);
                                    xl7VarArr[1] = xl7Var6;
                                    xl7VarArr[2] = xl7Var3;
                                    xl7VarArr[3] = xl7Var4;
                                    i3f.f(i26, xl7Var, a2, xl7Var7, xl7VarArr);
                                    a2.r = gm7.n(str);
                                    ur4Var = new ur4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || xcd.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((kac) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        xn7Var2 = xn7Var;
                                        xn7Var2.h = ur4Var;
                                    } else {
                                        xn7Var2 = xn7Var;
                                        xn7Var2.c.g(ur4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(xn7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    xl7Var2 = xl7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    xl7Var5 = xl7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            fy4Var = fy4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            xl7 xl7Var72 = ur4Var2.m;
                            ArrayList arrayList132 = this.j;
                            xl7[] xl7VarArr2 = new xl7[4];
                            xl7VarArr2[i] = !arrayList132.isEmpty() ? null : new xl7(arrayList132);
                            xl7VarArr2[1] = xl7Var6;
                            xl7VarArr2[2] = xl7Var3;
                            xl7VarArr2[3] = xl7Var4;
                            i3f.f(i26, xl7Var, a2, xl7Var72, xl7VarArr2);
                            a2.r = gm7.n(str);
                            ur4Var = new ur4(a2);
                            if (Objects.equals(str2, "audio/mpeg")) {
                            }
                            if (!z) {
                                size = arrayList12.size();
                                i7 = i;
                                while (i7 < size) {
                                }
                            }
                            arrayList2 = arrayList12;
                            i6 = i;
                            if (i5 == 0) {
                            }
                            xn7Var2 = xn7Var;
                            xn7Var2.h = ur4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(xn7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            xl7Var2 = xl7Var6;
                            a = str;
                            j4 = arrayList11;
                            xl7Var5 = xl7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    xl7Var2 = xl7Var6;
                    a = str;
                    j4 = arrayList11;
                    xl7Var5 = xl7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                xn7[] xn7VarArr = (xn7[]) arrayList8.toArray(new xn7[i]);
                this.G = xn7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[xn7VarArr.length][];
                    int[] iArr2 = new int[xn7VarArr.length];
                    long[] jArr3 = new long[xn7VarArr.length];
                    boolean[] zArr = new boolean[xn7VarArr.length];
                    for (int i38 = 0; i38 < xn7VarArr.length; i38++) {
                        jArr[i38] = new long[xn7VarArr[i38].b.b];
                        jArr3[i38] = xn7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < xn7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < xn7VarArr.length; i41++) {
                            if (!zArr[i41]) {
                                long j9 = jArr3[i41];
                                if (j9 <= j8) {
                                    i40 = i41;
                                    j8 = j9;
                                }
                            }
                        }
                        int i42 = iArr2[i40];
                        long[] jArr4 = jArr[i40];
                        jArr4[i42] = j3;
                        kac kacVar4 = xn7VarArr[i40].b;
                        xn7[] xn7VarArr2 = xn7VarArr;
                        j3 += kacVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = kacVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        xn7VarArr = xn7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.A();
                this.F.x0(new wn7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((un7) arrayDeque2.peek()).g.add(un7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
