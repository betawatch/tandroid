// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zyc extends zmb {
    public q9d n;
    public int o;
    public boolean p;
    public azc q;
    public s89 r;

    @Override // zmb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        azc azcVar = this.q;
        this.o = azcVar != null ? azcVar.e : 0;
    }

    @Override // zmb
    public final long b(t68 t68Var) {
        if ((t68Var.a[0] & 1) == 1) {
            return -1L;
        }
        q9d q9dVar = this.n;
        q9dVar.getClass();
        byte b = t68Var.a[0];
        azc azcVar = (azc) q9dVar.a;
        tv5[] tv5VarArr = (tv5[]) q9dVar.d;
        int i = tv5VarArr[(b >> 1) & (sv7.d4 >>> (8 - fef.a(tv5VarArr.length - 1)))].b ? azcVar.f : azcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = t68Var.a;
        int length = bArr.length;
        int i2 = t68Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            t68Var.L(copyOf.length, copyOf);
        } else {
            t68Var.M(i2);
        }
        byte[] bArr2 = t68Var.a;
        int i3 = t68Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // zmb
    public final boolean c(t68 t68Var, long j, rq4 rq4Var) {
        q9d q9dVar;
        if (this.n != null) {
            ((is4) rq4Var.b).getClass();
            return false;
        }
        azc azcVar = this.q;
        int i = 4;
        if (azcVar == null) {
            fef.c(1, t68Var, false);
            t68Var.s();
            int A = t68Var.A();
            int s = t68Var.s();
            int o = t68Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = t68Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            t68Var.o();
            int A2 = t68Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & sv7.O3) >> 4);
            t68Var.A();
            this.q = new azc(A, s, i2, i3, pow, pow2, Arrays.copyOf(t68Var.a, t68Var.c));
        } else {
            s89 s89Var = this.r;
            if (s89Var == null) {
                this.r = fef.b(t68Var, true, true);
            } else {
                int i4 = t68Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(t68Var.a, 0, bArr, 0, i4);
                short s2 = azcVar.a;
                int i5 = 5;
                fef.c(5, t68Var, false);
                int A3 = t68Var.A() + 1;
                nf1 nf1Var = new nf1(t68Var.a);
                int i6 = 3;
                nf1Var.n(t68Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = nf1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (nf1Var.f(16) != 0) {
                                throw w68.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = nf1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = nf1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                nf1Var.n(8);
                                nf1Var.n(16);
                                nf1Var.n(16);
                                nf1Var.n(6);
                                nf1Var.n(8);
                                int f4 = nf1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    nf1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw w68.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = nf1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = nf1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = nf1Var.f(i10) + 1;
                                    int f7 = nf1Var.f(i8);
                                    if (f7 > 0) {
                                        nf1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        nf1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                nf1Var.n(i8);
                                int f8 = nf1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        nf1Var.n(f8);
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
                        int f9 = nf1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (nf1Var.f(16) > 2) {
                                throw w68.a("residueType greater than 2 is not decodable", null);
                            }
                            nf1Var.n(24);
                            nf1Var.n(24);
                            nf1Var.n(24);
                            int f10 = nf1Var.f(i11) + 1;
                            nf1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((nf1Var.e() ? nf1Var.f(5) : 0) << 3) + nf1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        nf1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = nf1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = nf1Var.f(16);
                            if (f12 != 0) {
                                lqd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = nf1Var.e() ? nf1Var.f(4) + 1 : 1;
                                if (nf1Var.e()) {
                                    int f14 = nf1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        nf1Var.n(fef.a(i32));
                                        nf1Var.n(fef.a(i32));
                                    }
                                }
                                if (nf1Var.f(2) != 0) {
                                    throw w68.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        nf1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    nf1Var.n(8);
                                    nf1Var.n(8);
                                    nf1Var.n(8);
                                }
                            }
                        }
                        int f15 = nf1Var.f(6) + 1;
                        tv5[] tv5VarArr = new tv5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = nf1Var.e();
                            nf1Var.f(16);
                            nf1Var.f(16);
                            nf1Var.f(8);
                            tv5VarArr[i35] = new tv5((byte) 4, e);
                        }
                        if (!nf1Var.e()) {
                            throw w68.a("framing bit after modes not set as expected", null);
                        }
                        q9dVar = new q9d(azcVar, s89Var, bArr, tv5VarArr);
                    } else {
                        if (nf1Var.f(24) != 5653314) {
                            throw w68.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((nf1Var.d << 3) + nf1Var.e), null);
                        }
                        int f16 = nf1Var.f(16);
                        int f17 = nf1Var.f(24);
                        if (nf1Var.e()) {
                            nf1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += nf1Var.f(fef.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = nf1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    nf1Var.n(5);
                                } else if (nf1Var.e()) {
                                    nf1Var.n(5);
                                }
                            }
                        }
                        int f18 = nf1Var.f(4);
                        if (f18 > 2) {
                            throw w68.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            nf1Var.n(32);
                            nf1Var.n(32);
                            int f19 = nf1Var.f(4) + 1;
                            nf1Var.n(1);
                            nf1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        q9dVar = null;
        this.n = q9dVar;
        if (q9dVar == null) {
            return true;
        }
        azc azcVar2 = (azc) q9dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(azcVar2.g);
        arrayList.add((byte[]) q9dVar.c);
        lm7 a = bzc.a(zu5.r((String[]) ((s89) q9dVar.b).b));
        hs4 hs4Var = new hs4();
        hs4Var.r = um7.n("audio/ogg");
        hs4Var.s = um7.n("audio/vorbis");
        hs4Var.i = azcVar2.d;
        hs4Var.j = azcVar2.c;
        hs4Var.M = azcVar2.a;
        hs4Var.O = azcVar2.b;
        hs4Var.v = arrayList;
        hs4Var.l = a;
        rq4Var.b = new is4(hs4Var);
        return true;
    }

    @Override // zmb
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
