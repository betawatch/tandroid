// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zu7 implements lf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public nf4 F;
    public yu7[] G;
    public long[][] H;
    public int I;
    public final lxb a;
    public final int b;
    public final boolean c;
    public final td8 d;
    public final td8 e;
    public final td8 f;
    public final td8 g;
    public final ArrayDeque h;
    public final iga i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public up9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public td8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public zu7(lxb lxbVar, int i) {
        this.a = lxbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        uv4 uv4Var = r06.b;
        this.m = up9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new iga();
        this.j = new ArrayList();
        this.g = new td8(16);
        this.h = new ArrayDeque();
        this.d = new td8(dmf.a);
        this.e = new td8(6);
        this.f = new td8();
        this.s = -1;
        this.F = nf4.v;
        this.G = new yu7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof qm1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw wd8.d("Atom size less than header length (unsupported).");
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
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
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
        td8 td8Var;
        char c2;
        char c3;
        yu7[] yu7VarArr;
        int i4;
        boolean z;
        ws7 ws7Var;
        boolean z2;
        boolean z3;
        vu7 vu7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                td8 td8Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = mf4Var.getPosition() + j5;
                        td8 td8Var3 = this.r;
                        if (td8Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                p41Var.a = mf4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    p41Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                mf4Var.u((int) j5);
                            }
                        } else {
                            mf4Var.readFully(td8Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                td8Var3.N(8);
                                int i7 = td8Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    td8Var3.O(4);
                                    while (true) {
                                        if (td8Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = td8Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((vu7) arrayDeque.peek()).f.add(new wu7(this.o, td8Var3));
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
                            long position3 = mf4Var.getPosition();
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
                                    yu7[] yu7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= yu7VarArr2.length) {
                                        break;
                                    }
                                    yu7 yu7Var = yu7VarArr2[i9];
                                    int i13 = yu7Var.g;
                                    n4e n4eVar = yu7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == n4eVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = n4eVar.f[i13];
                                        if (yu7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (yu7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = n4eVar.c[i13];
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
                            yu7 yu7Var2 = this.G[i8];
                            m4e m4eVar = yu7Var2.c;
                            n4e n4eVar2 = yu7Var2.b;
                            e4e e4eVar = yu7Var2.a;
                            int i16 = yu7Var2.g;
                            long[] jArr2 = n4eVar2.c;
                            int[] iArr = n4eVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            e9e e9eVar = yu7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                p41Var.a = j15;
                                return 1;
                            }
                            boolean z9 = e4eVar.h;
                            int i18 = e4eVar.k;
                            bx4 bx4Var = e4eVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            mf4Var.u((int) j16);
                            String str = bx4Var.t;
                            String str2 = bx4Var.t;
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
                                bx4 bx4Var2 = yu7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        cy7.b(i17, td8Var2);
                                        m4eVar.e(7, td8Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (bx4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            td8Var2.K(4);
                                            mf4Var.b(0, 4, td8Var2.a);
                                            mf4Var.s();
                                            hv7 hv7Var = new hv7();
                                            if (hv7Var.a(td8Var2.m()) && !Objects.equals(bx4Var2.t, hv7Var.b)) {
                                                ax4 a = bx4Var2.a();
                                                String str3 = hv7Var.b;
                                                str3.getClass();
                                                a.s = ht7.n(str3);
                                                bx4Var2 = new bx4(a);
                                            }
                                            m4eVar.g(bx4Var2);
                                            yu7Var2.h = null;
                                        } else if (fjf.e(str2)) {
                                            m4eVar.g(fjf.h(mf4Var, i17, bx4Var2));
                                            yu7Var2.h = null;
                                        }
                                    }
                                    if (e9eVar != null) {
                                        e9eVar.c(mf4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = m4eVar.f(mf4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                td8 td8Var4 = this.e;
                                byte[] bArr = td8Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || dmf.e(bx4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = dmf.e(bx4Var);
                                            i = i18 + i2;
                                        }
                                        mf4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        td8Var4.N(0);
                                        int m = td8Var4.m();
                                        if (m < 0) {
                                            throw wd8.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        td8 td8Var5 = this.d;
                                        td8Var5.N(0);
                                        m4eVar.e(4, td8Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            m4eVar.e(i2, td8Var4);
                                            this.u += i2;
                                            if (dmf.d(bArr, i2, bx4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = m4eVar.f(mf4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = n4eVar2.f[i16];
                            int i24 = n4eVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (e9eVar != null) {
                                e9eVar.b(m4eVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == n4eVar2.b) {
                                    e9eVar.a(m4eVar, null);
                                }
                            } else {
                                m4eVar.a(j17, i25, i23, 0, null);
                            }
                            yu7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                ujd.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            n4e n4eVar3 = (n4e) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = n4eVar3.b;
                            long[] jArr3 = n4eVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = n4eVar3.c[i27];
                                if (mf4Var.getPosition() != j18) {
                                    p41Var.a = j18;
                                    return 1;
                                }
                                int i29 = n4eVar3.d[this.D];
                                td8Var2.K(i29);
                                mf4Var.readFully(td8Var2.a, 0, i29);
                                String y = td8Var2.y(Math.min(td8Var2.H(), td8Var2.a()), StandardCharsets.UTF_8);
                                long n0 = ufe.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new sm1(n0, i30 < n4eVar3.b ? ufe.n0(jArr3[i30]) : ufe.n0(n4eVar3.i), false, new qb6(null, y)));
                                this.D++;
                                return 0;
                            }
                            yu7[] yu7VarArr3 = this.G;
                            int length = yu7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                yu7 yu7Var3 = yu7VarArr3[i31];
                                if (yu7Var3.a.l == n4eVar3.a.a) {
                                    bx4 bx4Var3 = yu7Var3.h;
                                    bx4Var3.getClass();
                                    ys7 ys7Var = bx4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (ys7Var != null) {
                                        z = z4;
                                        p06 p = r06.p();
                                        ws7[] ws7VarArr = ys7Var.a;
                                        int length2 = ws7VarArr.length;
                                        while (i5 < length2) {
                                            ws7 ws7Var2 = ws7VarArr[i5];
                                            yu7[] yu7VarArr4 = yu7VarArr3;
                                            int i32 = length;
                                            if (ws7.class.isAssignableFrom(ws7Var2.getClass())) {
                                                ws7Var = (ws7) ws7.class.cast(ws7Var2);
                                            }
                                            ws7Var = null;
                                            if (ws7Var != null) {
                                                p.c(ws7Var);
                                            }
                                            i5++;
                                            yu7VarArr3 = yu7VarArr4;
                                            length = i32;
                                        }
                                        yu7VarArr = yu7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        yu7VarArr = yu7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    ax4 a2 = bx4Var3.a();
                                    a2.l = new ys7(arrayList3);
                                    bx4 bx4Var4 = new bx4(a2);
                                    String str4 = bx4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || fjf.e(str4)) {
                                        yu7Var3.h = bx4Var4;
                                    } else {
                                        yu7Var3.c.g(bx4Var4);
                                        yu7Var3.h = null;
                                    }
                                } else {
                                    yu7VarArr = yu7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                yu7VarArr3 = yu7VarArr;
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
                        iga igaVar = this.i;
                        ArrayList arrayList4 = igaVar.a;
                        byte b2 = igaVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = mf4Var.getLength();
                                    int i33 = igaVar.c - 20;
                                    td8 td8Var6 = new td8(i33);
                                    mf4Var.readFully(td8Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        td8Var6.O(2);
                                        short q = td8Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            td8Var = td8Var6;
                                            arrayList4.add(new hga((length3 - igaVar.c) - td8Var6.o(), td8Var.o()));
                                        } else {
                                            td8Var6.O(8);
                                            td8Var = td8Var6;
                                        }
                                        i34++;
                                        td8Var6 = td8Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        p41Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        igaVar.b = (byte) 3;
                                        j4 = ((hga) arrayList4.get(0)).a;
                                        p41Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        ujd.a();
                                        return 0;
                                    }
                                    long position4 = mf4Var.getPosition();
                                    int length4 = (int) ((mf4Var.getLength() - mf4Var.getPosition()) - igaVar.c);
                                    td8 td8Var7 = new td8(length4);
                                    mf4Var.readFully(td8Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        hga hgaVar = (hga) arrayList4.get(i35);
                                        td8Var7.N((int) (hgaVar.a - position4));
                                        td8Var7.O(i6);
                                        int o = td8Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = td8Var7.y(o, charset);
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
                                                throw wd8.a("Invalid SEF name", null);
                                        }
                                        int i36 = hgaVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List D = iga.e.D(td8Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < D.size(); i37++) {
                                                List D2 = iga.d.D((CharSequence) D.get(i37));
                                                if (D2.size() != 3) {
                                                    throw wd8.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new r5b(Long.parseLong((String) D2.get(0)), 1 << (Integer.parseInt((String) D2.get(2)) - 1), Long.parseLong((String) D2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw wd8.a(null, e);
                                                }
                                            }
                                            this.j.add(new s5b(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            ujd.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    p41Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                td8 td8Var8 = new td8(8);
                                mf4Var.readFully(td8Var8.a, 0, 8);
                                igaVar.c = td8Var8.o() + 8;
                                if (td8Var8.m() != 1397048916) {
                                    p41Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = mf4Var.getPosition() - (igaVar.c - 12);
                                    p41Var.a = position;
                                    igaVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = mf4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            p41Var.a = j19;
                            i3 = 1;
                            igaVar.b = (byte) 1;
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
                    td8 td8Var9 = this.g;
                    if (i38 == 0) {
                        if (!mf4Var.d(td8Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        td8Var9.N(0);
                        this.p = td8Var9.C();
                        this.o = td8Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        mf4Var.readFully(td8Var9.a, 8, 8);
                        this.q += 8;
                        this.p = td8Var9.G();
                    } else if (j20 == 0) {
                        long length6 = mf4Var.getLength();
                        if (length6 == -1 && (vu7Var = (vu7) arrayDeque.peek()) != null) {
                            length6 = vu7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - mf4Var.getPosition()) + this.q;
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
                        long position5 = mf4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            td8Var2.K(8);
                            mf4Var.b(0, 8, td8Var2.a);
                            q11.a(td8Var2);
                            mf4Var.u(td8Var2.b);
                            mf4Var.s();
                        }
                        arrayDeque.push(new vu7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        v2h.q(i39 == 8);
                        v2h.q(this.p <= 2147483647L);
                        td8 td8Var10 = new td8((int) this.p);
                        System.arraycopy(td8Var9.a, 0, td8Var10.a, 0, 8);
                        this.r = td8Var10;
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

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        up9 up9Var;
        z5b a = unf.a(mf4Var, false);
        if (a != null) {
            up9Var = r06.u(a);
        } else {
            uv4 uv4Var = r06.b;
            up9Var = up9.e;
        }
        this.m = up9Var;
        return a == null;
    }

    @Override // lf4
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
                iga igaVar = this.i;
                igaVar.a.clear();
                igaVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (yu7 yu7Var : this.G) {
            n4e n4eVar = yu7Var.b;
            int a = n4eVar.a(j2);
            if (a == -1) {
                a = n4eVar.b(j2);
            }
            yu7Var.g = a;
            e9e e9eVar = yu7Var.d;
            if (e9eVar != null) {
                e9eVar.b = false;
                e9eVar.c = 0;
            }
        }
    }

    @Override // lf4
    public final List e() {
        return this.m;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        if ((this.b & 16) == 0) {
            nf4Var = new lq4(nf4Var, this.a);
        }
        this.F = nf4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((dz6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((dz6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((dz6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        ys7 ys7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        ys7 ys7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        ys7 ys7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        yu7 yu7Var;
        long j2;
        int i4;
        ys7 ys7Var4;
        bx4 bx4Var;
        int i5;
        int i6;
        yu7 yu7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        ws7 ws7Var;
        ws7 ws7Var2;
        ws7 ws7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((vu7) arrayDeque2.peek()).e != j) {
                break;
            }
            vu7 vu7Var = (vu7) arrayDeque2.pop();
            if (vu7Var.b == 1836019574) {
                vu7 u = vu7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    ys7Var = q11.f(u);
                    if (this.A) {
                        ys7Var.getClass();
                        ws7[] ws7VarArr = ys7Var.a;
                        int length = ws7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                ws7Var2 = null;
                                break;
                            }
                            ws7 ws7Var4 = ws7VarArr[i13];
                            if (dz6.class.isAssignableFrom(ws7Var4.getClass())) {
                                ws7Var2 = (ws7) dz6.class.cast(ws7Var4);
                            }
                            ws7Var2 = null;
                            if (ws7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        dz6 dz6Var = (dz6) ws7Var2;
                        if (dz6Var != null && dz6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = ws7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                ws7Var3 = null;
                                break;
                            }
                            ws7 ws7Var5 = ws7VarArr[i14];
                            if (dz6.class.isAssignableFrom(ws7Var5.getClass())) {
                                ws7Var3 = (ws7) dz6.class.cast(ws7Var5);
                            }
                            ws7Var3 = null;
                            if (ws7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        dz6 dz6Var2 = (dz6) ws7Var3;
                        dz6Var2.getClass();
                        ArrayList d = dz6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = cz6.f(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (ys7Var != null && (i12 & 64) != 0) {
                            ws7[] ws7VarArr2 = ys7Var.a;
                            int length3 = ws7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    ws7Var = null;
                                    break;
                                }
                                ws7 ws7Var6 = ws7VarArr2[i16];
                                if (dz6.class.isAssignableFrom(ws7Var6.getClass())) {
                                    ws7Var = (ws7) dz6.class.cast(ws7Var6);
                                }
                                ws7Var = null;
                                if (ws7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            dz6 dz6Var3 = (dz6) ws7Var;
                            if (dz6Var3 != null) {
                                long G = new td8(dz6Var3.b).G();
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
                    ys7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                v35 v35Var = new v35();
                wu7 v = vu7Var.v(1969517665);
                if (v != null) {
                    ys7Var2 = q11.k(v, (i12 & 512) != 0 ? 1 : i);
                    v35Var.b(ys7Var2);
                } else {
                    ys7Var2 = null;
                }
                wu7 v2 = vu7Var.v(1836476516);
                v2.getClass();
                ws7[] ws7VarArr3 = new ws7[1];
                ws7VarArr3[i] = q11.g(v2.e);
                ys7 ys7Var5 = new ys7(ws7VarArr3);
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
                ArrayList j4 = q11.j(vu7Var, v35Var, -9223372036854775807L, null, z2, z4, new c05(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    v2h.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    n4e n4eVar = (n4e) obj;
                    int i19 = n4eVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(n4eVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    n4e n4eVar2 = (n4e) obj2;
                    if (arrayList10.contains(Integer.valueOf(n4eVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(n4eVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = g0h.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    n4e n4eVar3 = (n4e) j4.get(i22);
                    ys7 ys7Var6 = ys7Var2;
                    int i24 = n4eVar3.b;
                    long[] jArr2 = n4eVar3.f;
                    ArrayList arrayList11 = j4;
                    e4e e4eVar = n4eVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        ys7Var3 = ys7Var5;
                    } else {
                        str = a;
                        boolean z6 = e4eVar.m;
                        bx4 bx4Var2 = e4eVar.g;
                        ys7Var3 = ys7Var5;
                        int i25 = e4eVar.l;
                        arrayList3 = arrayList8;
                        int i26 = e4eVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            m4e D0 = this.F.D0(i23, i26);
                            yu7 yu7Var3 = new yu7(e4eVar, n4eVar3, D0);
                            v35 v35Var2 = v35Var;
                            long j6 = e4eVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = n4eVar3.i;
                            }
                            D0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = bx4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = n4eVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            ax4 a2 = bx4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = bx4Var2.f;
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
                            int[] iArr = n4eVar3.h;
                            boolean z7 = n4eVar3.j;
                            if (!ht7.m(bx4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                yu7Var = yu7Var3;
                            } else {
                                int min = Math.min(z7 ? n4eVar3.b : iArr.length, 20);
                                v2h.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                yu7Var = yu7Var3;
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
                                        int i36 = n4eVar3.d[i35];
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
                                        xtd xtdVar = new xtd(j2);
                                        i4 = 1;
                                        ws7[] ws7VarArr4 = new ws7[1];
                                        ws7VarArr4[i] = xtdVar;
                                        ys7Var4 = new ys7(ws7VarArr4);
                                    } else {
                                        i4 = 1;
                                        ys7Var4 = null;
                                    }
                                    v35Var = v35Var2;
                                    if (i26 == i4 && (i8 = v35Var.a) != -1 && (i9 = v35Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    ys7 ys7Var7 = bx4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    ys7[] ys7VarArr = new ys7[4];
                                    ys7VarArr[i] = !arrayList13.isEmpty() ? null : new ys7(arrayList13);
                                    ys7VarArr[1] = ys7Var6;
                                    ys7VarArr[2] = ys7Var3;
                                    ys7VarArr[3] = ys7Var4;
                                    f0h.f(i26, ys7Var, a2, ys7Var7, ys7VarArr);
                                    a2.r = ht7.n(str);
                                    bx4Var = new bx4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || fjf.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((n4e) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        yu7Var2 = yu7Var;
                                        yu7Var2.h = bx4Var;
                                    } else {
                                        yu7Var2 = yu7Var;
                                        yu7Var2.c.g(bx4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(yu7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    ys7Var2 = ys7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    ys7Var5 = ys7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            v35Var = v35Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            ys7 ys7Var72 = bx4Var2.m;
                            ArrayList arrayList132 = this.j;
                            ys7[] ys7VarArr2 = new ys7[4];
                            ys7VarArr2[i] = !arrayList132.isEmpty() ? null : new ys7(arrayList132);
                            ys7VarArr2[1] = ys7Var6;
                            ys7VarArr2[2] = ys7Var3;
                            ys7VarArr2[3] = ys7Var4;
                            f0h.f(i26, ys7Var, a2, ys7Var72, ys7VarArr2);
                            a2.r = ht7.n(str);
                            bx4Var = new bx4(a2);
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
                            yu7Var2 = yu7Var;
                            yu7Var2.h = bx4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(yu7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            ys7Var2 = ys7Var6;
                            a = str;
                            j4 = arrayList11;
                            ys7Var5 = ys7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    ys7Var2 = ys7Var6;
                    a = str;
                    j4 = arrayList11;
                    ys7Var5 = ys7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                yu7[] yu7VarArr = (yu7[]) arrayList8.toArray(new yu7[i]);
                this.G = yu7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[yu7VarArr.length][];
                    int[] iArr2 = new int[yu7VarArr.length];
                    long[] jArr3 = new long[yu7VarArr.length];
                    boolean[] zArr = new boolean[yu7VarArr.length];
                    for (int i38 = 0; i38 < yu7VarArr.length; i38++) {
                        jArr[i38] = new long[yu7VarArr[i38].b.b];
                        jArr3[i38] = yu7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < yu7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < yu7VarArr.length; i41++) {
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
                        n4e n4eVar4 = yu7VarArr[i40].b;
                        yu7[] yu7VarArr2 = yu7VarArr;
                        j3 += n4eVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = n4eVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        yu7VarArr = yu7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.S();
                this.F.E0(new xu7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((vu7) arrayDeque2.peek()).g.add(vu7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
