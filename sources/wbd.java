// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wbd extends uwb {
    public omd n;
    public int o;
    public boolean p;
    public xbd q;
    public dw8 r;

    @Override // uwb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        xbd xbdVar = this.q;
        this.o = xbdVar != null ? xbdVar.e : 0;
    }

    @Override // uwb
    public final long b(ye8 ye8Var) {
        if ((ye8Var.a[0] & 1) == 1) {
            return -1L;
        }
        omd omdVar = this.n;
        omdVar.getClass();
        byte b = ye8Var.a[0];
        xbd xbdVar = (xbd) omdVar.b;
        x16[] x16VarArr = (x16[]) omdVar.e;
        int i = x16VarArr[(b >> 1) & (j38.d4 >>> (8 - prf.a(x16VarArr.length - 1)))].b ? xbdVar.f : xbdVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = ye8Var.a;
        int length = bArr.length;
        int i2 = ye8Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            ye8Var.L(copyOf.length, copyOf);
        } else {
            ye8Var.M(i2);
        }
        byte[] bArr2 = ye8Var.a;
        int i3 = ye8Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // uwb
    public final boolean c(ye8 ye8Var, long j, s8b s8bVar) {
        omd omdVar;
        int i;
        long j2;
        if (this.n != null) {
            ((ix4) s8bVar.b).getClass();
            return false;
        }
        xbd xbdVar = this.q;
        int i2 = 4;
        if (xbdVar == null) {
            prf.c(1, ye8Var, false);
            ye8Var.s();
            int A = ye8Var.A();
            int s = ye8Var.s();
            int o = ye8Var.o();
            int i3 = o <= 0 ? -1 : o;
            int o2 = ye8Var.o();
            int i4 = o2 <= 0 ? -1 : o2;
            ye8Var.o();
            int A2 = ye8Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            ye8Var.A();
            this.q = new xbd(A, s, i3, i4, pow, pow2, Arrays.copyOf(ye8Var.a, ye8Var.c));
        } else {
            dw8 dw8Var = this.r;
            if (dw8Var == null) {
                this.r = prf.b(ye8Var, true, true);
            } else {
                int i5 = ye8Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(ye8Var.a, 0, bArr, 0, i5);
                short s2 = xbdVar.a;
                int i6 = 5;
                prf.c(5, ye8Var, false);
                int A3 = ye8Var.A() + 1;
                dh1 dh1Var = new dh1(ye8Var.a);
                int i7 = 3;
                dh1Var.n(ye8Var.b << 3);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (i8 >= A3) {
                        int i12 = 6;
                        int f = dh1Var.f(6) + 1;
                        for (int i13 = 0; i13 < f; i13++) {
                            if (dh1Var.f(16) != 0) {
                                throw bf8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i14 = 1;
                        int f2 = dh1Var.f(6) + 1;
                        int i15 = 0;
                        while (i15 < f2) {
                            int f3 = dh1Var.f(i11);
                            if (f3 == 0) {
                                int i16 = 8;
                                dh1Var.n(8);
                                dh1Var.n(16);
                                dh1Var.n(16);
                                dh1Var.n(6);
                                dh1Var.n(8);
                                int f4 = dh1Var.f(4) + 1;
                                int i17 = 0;
                                while (i17 < f4) {
                                    dh1Var.n(i16);
                                    i17++;
                                    i16 = 8;
                                }
                            } else {
                                if (f3 != i14) {
                                    throw bf8.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = dh1Var.f(5);
                                int[] iArr = new int[f5];
                                int i18 = -1;
                                for (int i19 = 0; i19 < f5; i19++) {
                                    int f6 = dh1Var.f(4);
                                    iArr[i19] = f6;
                                    if (f6 > i18) {
                                        i18 = f6;
                                    }
                                }
                                int i20 = i18 + 1;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    iArr2[i21] = dh1Var.f(i10) + 1;
                                    int f7 = dh1Var.f(i9);
                                    if (f7 > 0) {
                                        dh1Var.n(8);
                                    }
                                    int i22 = i20;
                                    int i23 = 0;
                                    for (int i24 = 1; i23 < (i24 << f7); i24 = 1) {
                                        dh1Var.n(8);
                                        i23++;
                                    }
                                    i21++;
                                    i20 = i22;
                                    i10 = 3;
                                    i9 = 2;
                                }
                                dh1Var.n(i9);
                                int f8 = dh1Var.f(4);
                                int i25 = 0;
                                int i26 = 0;
                                for (int i27 = 0; i27 < f5; i27++) {
                                    i25 += iArr2[iArr[i27]];
                                    while (i26 < i25) {
                                        dh1Var.n(f8);
                                        i26++;
                                    }
                                }
                            }
                            i15++;
                            i10 = 3;
                            i12 = 6;
                            i9 = 2;
                            i14 = 1;
                            i11 = 16;
                        }
                        int i28 = i12;
                        int f9 = dh1Var.f(i28) + 1;
                        int i29 = 0;
                        while (i29 < f9) {
                            if (dh1Var.f(16) > 2) {
                                throw bf8.a("residueType greater than 2 is not decodable", null);
                            }
                            dh1Var.n(24);
                            dh1Var.n(24);
                            dh1Var.n(24);
                            int f10 = dh1Var.f(i28) + 1;
                            dh1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i30 = 0; i30 < f10; i30++) {
                                iArr3[i30] = ((dh1Var.e() ? dh1Var.f(5) : 0) << 3) + dh1Var.f(3);
                            }
                            for (int i31 = 0; i31 < f10; i31++) {
                                for (int i32 = 0; i32 < 8; i32++) {
                                    if ((iArr3[i31] & (1 << i32)) != 0) {
                                        dh1Var.n(8);
                                    }
                                }
                            }
                            i29++;
                            i28 = 6;
                        }
                        int f11 = dh1Var.f(i28) + 1;
                        for (int i33 = 0; i33 < f11; i33++) {
                            int f12 = dh1Var.f(16);
                            if (f12 != 0) {
                                j3e.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = dh1Var.e() ? dh1Var.f(4) + 1 : 1;
                                if (dh1Var.e()) {
                                    int f14 = dh1Var.f(8) + 1;
                                    for (int i34 = 0; i34 < f14; i34++) {
                                        int i35 = s2 - 1;
                                        dh1Var.n(prf.a(i35));
                                        dh1Var.n(prf.a(i35));
                                    }
                                }
                                if (dh1Var.f(2) != 0) {
                                    throw bf8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i36 = 0; i36 < s2; i36++) {
                                        dh1Var.n(4);
                                    }
                                }
                                for (int i37 = 0; i37 < f13; i37++) {
                                    dh1Var.n(8);
                                    dh1Var.n(8);
                                    dh1Var.n(8);
                                }
                            }
                        }
                        int f15 = dh1Var.f(6) + 1;
                        x16[] x16VarArr = new x16[f15];
                        for (int i38 = 0; i38 < f15; i38++) {
                            boolean e = dh1Var.e();
                            dh1Var.f(16);
                            dh1Var.f(16);
                            dh1Var.f(8);
                            x16VarArr[i38] = new x16((byte) 4, e);
                        }
                        if (!dh1Var.e()) {
                            throw bf8.a("framing bit after modes not set as expected", null);
                        }
                        omdVar = new omd(xbdVar, dw8Var, bArr, x16VarArr, (byte) 19);
                    } else {
                        if (dh1Var.f(24) != 5653314) {
                            throw bf8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((dh1Var.d << 3) + dh1Var.e), null);
                        }
                        int f16 = dh1Var.f(16);
                        int f17 = dh1Var.f(24);
                        if (dh1Var.e()) {
                            dh1Var.n(i6);
                            for (int i39 = 0; i39 < f17; i39 += dh1Var.f(prf.a(f17 - i39))) {
                            }
                        } else {
                            boolean e2 = dh1Var.e();
                            for (int i40 = 0; i40 < f17; i40++) {
                                if (!e2) {
                                    dh1Var.n(i6);
                                } else if (dh1Var.e()) {
                                    dh1Var.n(i6);
                                }
                            }
                        }
                        int f18 = dh1Var.f(i2);
                        if (f18 > 2) {
                            throw bf8.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            dh1Var.n(32);
                            dh1Var.n(32);
                            int f19 = dh1Var.f(i2) + 1;
                            dh1Var.n(1);
                            if (f18 != 1) {
                                i = A3;
                                j2 = f17 * f16;
                            } else if (f16 != 0) {
                                i = A3;
                                j2 = (long) Math.floor(Math.pow(f17, 1.0d / f16));
                            } else {
                                i = A3;
                                j2 = 0;
                            }
                            dh1Var.n((int) (j2 * f19));
                        } else {
                            i = A3;
                        }
                        i8++;
                        i7 = i10;
                        A3 = i;
                        i2 = 4;
                        i6 = 5;
                    }
                }
            }
        }
        omdVar = null;
        this.n = omdVar;
        if (omdVar == null) {
            return true;
        }
        xbd xbdVar2 = (xbd) omdVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(xbdVar2.g);
        arrayList.add((byte[]) omdVar.d);
        qt7 a = ybd.a(b16.r((String[]) ((dw8) omdVar.c).b));
        hx4 hx4Var = new hx4();
        hx4Var.r = zt7.n("audio/ogg");
        hx4Var.s = zt7.n("audio/vorbis");
        hx4Var.i = xbdVar2.d;
        hx4Var.j = xbdVar2.c;
        hx4Var.M = xbdVar2.a;
        hx4Var.O = xbdVar2.b;
        hx4Var.v = arrayList;
        hx4Var.l = a;
        s8bVar.b = new ix4(hx4Var);
        return true;
    }

    @Override // uwb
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
