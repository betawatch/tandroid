// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xyc extends wmb {
    public o9d n;
    public int o;
    public boolean p;
    public yyc q;
    public r89 r;

    @Override // wmb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        yyc yycVar = this.q;
        this.o = yycVar != null ? yycVar.e : 0;
    }

    @Override // wmb
    public final long b(s68 s68Var) {
        if ((s68Var.a[0] & 1) == 1) {
            return -1L;
        }
        o9d o9dVar = this.n;
        o9dVar.getClass();
        byte b = s68Var.a[0];
        yyc yycVar = (yyc) o9dVar.a;
        sv5[] sv5VarArr = (sv5[]) o9dVar.d;
        int i = sv5VarArr[(b >> 1) & (rv7.d4 >>> (8 - def.a(sv5VarArr.length - 1)))].b ? yycVar.f : yycVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = s68Var.a;
        int length = bArr.length;
        int i2 = s68Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            s68Var.L(copyOf.length, copyOf);
        } else {
            s68Var.M(i2);
        }
        byte[] bArr2 = s68Var.a;
        int i3 = s68Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // wmb
    public final boolean c(s68 s68Var, long j, qq4 qq4Var) {
        o9d o9dVar;
        if (this.n != null) {
            ((hs4) qq4Var.b).getClass();
            return false;
        }
        yyc yycVar = this.q;
        int i = 4;
        if (yycVar == null) {
            def.c(1, s68Var, false);
            s68Var.s();
            int A = s68Var.A();
            int s = s68Var.s();
            int o = s68Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = s68Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            s68Var.o();
            int A2 = s68Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & rv7.O3) >> 4);
            s68Var.A();
            this.q = new yyc(A, s, i2, i3, pow, pow2, Arrays.copyOf(s68Var.a, s68Var.c));
        } else {
            r89 r89Var = this.r;
            if (r89Var == null) {
                this.r = def.b(s68Var, true, true);
            } else {
                int i4 = s68Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(s68Var.a, 0, bArr, 0, i4);
                short s2 = yycVar.a;
                int i5 = 5;
                def.c(5, s68Var, false);
                int A3 = s68Var.A() + 1;
                nf1 nf1Var = new nf1(s68Var.a);
                int i6 = 3;
                nf1Var.n(s68Var.b << 3);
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
                                throw v68.a("placeholder of time domain transforms not zeroed out", null);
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
                                    throw v68.a("floor type greater than 1 not decodable: " + f3, null);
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
                                throw v68.a("residueType greater than 2 is not decodable", null);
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
                                jqd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = nf1Var.e() ? nf1Var.f(4) + 1 : 1;
                                if (nf1Var.e()) {
                                    int f14 = nf1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        nf1Var.n(def.a(i32));
                                        nf1Var.n(def.a(i32));
                                    }
                                }
                                if (nf1Var.f(2) != 0) {
                                    throw v68.a("to reserved bits must be zero after mapping coupling steps", null);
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
                        sv5[] sv5VarArr = new sv5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = nf1Var.e();
                            nf1Var.f(16);
                            nf1Var.f(16);
                            nf1Var.f(8);
                            sv5VarArr[i35] = new sv5((byte) 4, e);
                        }
                        if (!nf1Var.e()) {
                            throw v68.a("framing bit after modes not set as expected", null);
                        }
                        o9dVar = new o9d(yycVar, r89Var, bArr, sv5VarArr);
                    } else {
                        if (nf1Var.f(24) != 5653314) {
                            throw v68.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((nf1Var.d << 3) + nf1Var.e), null);
                        }
                        int f16 = nf1Var.f(16);
                        int f17 = nf1Var.f(24);
                        if (nf1Var.e()) {
                            nf1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += nf1Var.f(def.a(f17 - i36))) {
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
                            throw v68.a("lookup type greater than 2 not decodable: " + f18, null);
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
        o9dVar = null;
        this.n = o9dVar;
        if (o9dVar == null) {
            return true;
        }
        yyc yycVar2 = (yyc) o9dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(yycVar2.g);
        arrayList.add((byte[]) o9dVar.c);
        km7 a = zyc.a(yu5.r((String[]) ((r89) o9dVar.b).b));
        gs4 gs4Var = new gs4();
        gs4Var.r = tm7.n("audio/ogg");
        gs4Var.s = tm7.n("audio/vorbis");
        gs4Var.i = yycVar2.d;
        gs4Var.j = yycVar2.c;
        gs4Var.M = yycVar2.a;
        gs4Var.O = yycVar2.b;
        gs4Var.v = arrayList;
        gs4Var.l = a;
        qq4Var.b = new hs4(gs4Var);
        return true;
    }

    @Override // wmb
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
