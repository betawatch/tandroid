// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vwc extends dlb {
    public k7d n;
    public int o;
    public boolean p;
    public wwc q;
    public tf8 r;

    @Override // dlb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        wwc wwcVar = this.q;
        this.o = wwcVar != null ? wwcVar.e : 0;
    }

    @Override // dlb
    public final long b(o58 o58Var) {
        if ((o58Var.a[0] & 1) == 1) {
            return -1L;
        }
        k7d k7dVar = this.n;
        k7dVar.getClass();
        byte b = o58Var.a[0];
        wwc wwcVar = (wwc) k7dVar.a;
        vu5[] vu5VarArr = (vu5[]) k7dVar.d;
        int i = vu5VarArr[(b >> 1) & (ru7.d4 >>> (8 - zbf.a(vu5VarArr.length - 1)))].b ? wwcVar.f : wwcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = o58Var.a;
        int length = bArr.length;
        int i2 = o58Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            o58Var.L(copyOf.length, copyOf);
        } else {
            o58Var.M(i2);
        }
        byte[] bArr2 = o58Var.a;
        int i3 = o58Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // dlb
    public final boolean c(o58 o58Var, long j, bq4 bq4Var) {
        k7d k7dVar;
        if (this.n != null) {
            ((sr4) bq4Var.b).getClass();
            return false;
        }
        wwc wwcVar = this.q;
        int i = 4;
        if (wwcVar == null) {
            zbf.c(1, o58Var, false);
            o58Var.s();
            int A = o58Var.A();
            int s = o58Var.s();
            int o = o58Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = o58Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            o58Var.o();
            int A2 = o58Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & ru7.O3) >> 4);
            o58Var.A();
            this.q = new wwc(A, s, i2, i3, pow, pow2, Arrays.copyOf(o58Var.a, o58Var.c));
        } else {
            tf8 tf8Var = this.r;
            if (tf8Var == null) {
                this.r = zbf.b(o58Var, true, true);
            } else {
                int i4 = o58Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(o58Var.a, 0, bArr, 0, i4);
                short s2 = wwcVar.a;
                int i5 = 5;
                zbf.c(5, o58Var, false);
                int A3 = o58Var.A() + 1;
                jf1 jf1Var = new jf1(o58Var.a);
                int i6 = 3;
                jf1Var.n(o58Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = jf1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (jf1Var.f(16) != 0) {
                                throw r58.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = jf1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = jf1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                jf1Var.n(8);
                                jf1Var.n(16);
                                jf1Var.n(16);
                                jf1Var.n(6);
                                jf1Var.n(8);
                                int f4 = jf1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    jf1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw r58.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = jf1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = jf1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = jf1Var.f(i10) + 1;
                                    int f7 = jf1Var.f(i8);
                                    if (f7 > 0) {
                                        jf1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        jf1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                jf1Var.n(i8);
                                int f8 = jf1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        jf1Var.n(f8);
                                        i24++;
                                    }
                                }
                            }
                            i14++;
                            i10 = 3;
                            i11 = 6;
                            i8 = 2;
                            i = 4;
                            i9 = 16;
                            i5 = 5;
                            i13 = 1;
                        }
                        int f9 = jf1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (jf1Var.f(16) > 2) {
                                throw r58.a("residueType greater than 2 is not decodable", null);
                            }
                            jf1Var.n(24);
                            jf1Var.n(24);
                            jf1Var.n(24);
                            int f10 = jf1Var.f(i11) + 1;
                            jf1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((jf1Var.e() ? jf1Var.f(5) : 0) << 3) + jf1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        jf1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = jf1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = jf1Var.f(16);
                            if (f12 != 0) {
                                hod.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = jf1Var.e() ? jf1Var.f(4) + 1 : 1;
                                if (jf1Var.e()) {
                                    int f14 = jf1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        jf1Var.n(zbf.a(i32));
                                        jf1Var.n(zbf.a(i32));
                                    }
                                }
                                if (jf1Var.f(2) != 0) {
                                    throw r58.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        jf1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    jf1Var.n(8);
                                    jf1Var.n(8);
                                    jf1Var.n(8);
                                }
                            }
                        }
                        int f15 = jf1Var.f(6) + 1;
                        vu5[] vu5VarArr = new vu5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = jf1Var.e();
                            jf1Var.f(16);
                            jf1Var.f(16);
                            jf1Var.f(8);
                            vu5VarArr[i35] = new vu5((byte) 4, e);
                        }
                        if (!jf1Var.e()) {
                            throw r58.a("framing bit after modes not set as expected", null);
                        }
                        k7dVar = new k7d(wwcVar, tf8Var, bArr, vu5VarArr);
                    } else {
                        if (jf1Var.f(24) != 5653314) {
                            throw r58.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((jf1Var.d << 3) + jf1Var.e), null);
                        }
                        int f16 = jf1Var.f(16);
                        int f17 = jf1Var.f(24);
                        if (jf1Var.e()) {
                            jf1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += jf1Var.f(zbf.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = jf1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    jf1Var.n(5);
                                } else if (jf1Var.e()) {
                                    jf1Var.n(5);
                                }
                            }
                        }
                        int f18 = jf1Var.f(4);
                        if (f18 > 2) {
                            throw r58.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            jf1Var.n(32);
                            jf1Var.n(32);
                            int f19 = jf1Var.f(4) + 1;
                            jf1Var.n(1);
                            jf1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        k7dVar = null;
        this.n = k7dVar;
        if (k7dVar == null) {
            return true;
        }
        wwc wwcVar2 = (wwc) k7dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(wwcVar2.g);
        arrayList.add((byte[]) k7dVar.c);
        kl7 a = xwc.a(bu5.r((String[]) ((tf8) k7dVar.b).b));
        rr4 rr4Var = new rr4();
        rr4Var.r = tl7.n("audio/ogg");
        rr4Var.s = tl7.n("audio/vorbis");
        rr4Var.i = wwcVar2.d;
        rr4Var.j = wwcVar2.c;
        rr4Var.M = wwcVar2.a;
        rr4Var.O = wwcVar2.b;
        rr4Var.v = arrayList;
        rr4Var.l = a;
        bq4Var.b = new sr4(rr4Var);
        return true;
    }

    @Override // dlb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
