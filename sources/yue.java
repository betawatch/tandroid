// default package

import android.graphics.Color;
import android.util.SparseIntArray;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yue {
    public int a;
    public zue b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public long j;
    public long k;
    public long l;
    public long m;
    public float p;
    public boolean q;
    public c1d r;
    public mbd s;
    public int t;
    public String u;
    public String v;
    public k1c w;
    public k1c x;
    public vue y;
    public boolean z;
    public int n = 45;
    public String o = "";
    public final float[] A = new float[3];

    public static int a(SparseIntArray sparseIntArray, int... iArr) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            if (sparseIntArray.indexOfKey(iArr[i5]) >= 0) {
                try {
                    int i6 = sparseIntArray.get(iArr[i5]);
                    i2 += Color.red(i6);
                    i3 += Color.green(i6);
                    i4 += Color.blue(i6);
                    i++;
                } catch (Exception unused) {
                }
            }
        }
        if (i == 0) {
            return 0;
        }
        return Color.argb(ws7.d4, i2 / i, i3 / i, i4 / i);
    }

    public static int c(SparseIntArray sparseIntArray, int i) {
        int i2;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey < 0 && (i2 = ave.am.get(i, -1)) >= 0) {
            indexOfKey = sparseIntArray.indexOfKey(i2);
        }
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : ave.Zl[i];
    }

    public static void g(SparseIntArray sparseIntArray) {
        for (int i = ave.kb; i < ave.rb; i++) {
            sparseIntArray.delete(i);
            sparseIntArray.put(i, ave.Zl[i]);
        }
        for (int i2 = ave.sb; i2 < ave.Ec; i2++) {
            sparseIntArray.delete(i2);
            sparseIntArray.put(i2, ave.Zl[i2]);
        }
        for (int i3 = ave.Fc; i3 < ave.Nc; i3++) {
            sparseIntArray.delete(i3);
            sparseIntArray.put(i3, ave.Zl[i3]);
        }
    }

    public final int b(int i, int i2) {
        float[] fArr = this.A;
        Color.colorToHSV(i2, fArr);
        float f = fArr[0];
        Color.colorToHSV(i, fArr);
        float f2 = fArr[1];
        if (f2 <= 0.0f) {
            fArr[0] = f;
        }
        fArr[1] = loa.y(f2, 0.6f, 1.0f, 0.0f);
        fArr[2] = loa.z(fArr[2], 0.05f, 1.0f, 0.0f);
        return Color.HSVToColor(30, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x05ce, code lost:
    
        if (r13 < 85.0f) goto L232;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x05e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        int valueAt;
        int i;
        float f;
        int i2;
        int i3;
        boolean O1;
        int i4;
        char c;
        int valueAt2;
        int valueAt3;
        int i5;
        c1d c1dVar;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float[] P0 = ave.P0(1);
        float[] P02 = ave.P0(2);
        Color.colorToHSV(this.b.b0, P0);
        Color.colorToHSV(this.c, P02);
        boolean o = this.b.o();
        if (this.c != this.b.b0 || this.d != 0) {
            int i13 = 0;
            while (true) {
                int[] iArr = ave.Zl;
                if (i13 >= iArr.length) {
                    break;
                }
                if (!ave.bm.contains(Integer.valueOf(i13))) {
                    int indexOfKey = sparseIntArray.indexOfKey(i13);
                    if (indexOfKey < 0) {
                        int i14 = ave.am.get(i13, -1);
                        if (i14 < 0 || sparseIntArray.indexOfKey(i14) < 0) {
                            valueAt = iArr[i13];
                        }
                    } else {
                        valueAt = sparseIntArray.valueAt(indexOfKey);
                    }
                    int A = ave.A(P0, P02, valueAt, o, valueAt);
                    if (A != valueAt) {
                        sparseIntArray2.put(i13, A);
                    }
                }
                i13++;
            }
        }
        int i15 = this.e;
        if ((i15 == 0 && this.c == 0) || this.f == 0) {
            i = 1;
            c = 2;
            f = 0.705f;
            i2 = 0;
            i3 = 3;
            i4 = 0;
        } else {
            if (i15 == 0) {
                i15 = this.c;
            }
            int i16 = ave.lb;
            int i17 = sparseIntArray.get(i16);
            if (i17 == 0) {
                i17 = ave.Zl[i16];
            }
            int i18 = i17;
            i = 1;
            int G0 = pm.G0(i15, ave.A(P0, P02, i18, o, i18));
            char c2 = 2;
            int G02 = pm.G0(i15, this.f);
            f = 0.705f;
            int i19 = this.g;
            i2 = 0;
            int i20 = this.e;
            i3 = 3;
            int i21 = this.f;
            if (i19 != 0) {
                int y0 = pm.y0(pm.y0(i20, i21), this.g);
                int i22 = this.h;
                if (i22 != 0) {
                    y0 = pm.y0(y0, i22);
                }
                O1 = pm.B(y0) > 0.705f;
            } else {
                O1 = ave.O1(i20, i21);
            }
            i4 = (!O1 || G0 > 35000 || G02 > 35000) ? 0 : 1;
            float[] P03 = ave.P0(3);
            float[] P04 = ave.P0(4);
            Color.colorToHSV(i18, P03);
            Color.colorToHSV(i15, P04);
            float min = Math.min((P03[1] * 1.5f) / P0[1], 1.0f);
            P03[0] = (P04[0] - P03[0]) + P0[0];
            P03[1] = (P04[1] * P0[1]) / P03[1];
            float f2 = ((((P04[2] / P03[2]) + min) - 1.0f) * P0[2]) / min;
            P03[2] = f2;
            c = c2;
            if (f2 >= 0.3f) {
                i15 = Color.HSVToColor(ws7.d4, P03);
                c = c2;
            }
        }
        int i23 = (i15 == 0 || (((i11 = this.b.b0) == 0 || i15 == i11) && ((i12 = this.c) == 0 || i12 == i15))) ? i2 : i;
        if (i23 != 0 || this.d != 0) {
            int i24 = this.d;
            if (i24 != 0) {
                Color.colorToHSV(i24, P02);
            } else {
                Color.colorToHSV(i15, P02);
            }
            for (int i25 = ave.sb; i25 < ave.Ec; i25++) {
                int indexOfKey2 = sparseIntArray.indexOfKey(i25);
                if (indexOfKey2 < 0) {
                    int i26 = ave.am.get(i25, -1);
                    if (i26 < 0 || sparseIntArray.get(i26, -1) < 0) {
                        valueAt3 = ave.Zl[i25];
                    }
                } else {
                    valueAt3 = sparseIntArray.valueAt(indexOfKey2);
                }
                int A2 = ave.A(P0, P02, valueAt3, o, valueAt3);
                if (A2 != valueAt3) {
                    sparseIntArray2.put(i25, A2);
                }
            }
            int[] iArr2 = ave.ql;
            int length = iArr2.length;
            for (int i27 = i2; i27 < length; i27++) {
                int i28 = iArr2[i27];
                int indexOfKey3 = sparseIntArray.indexOfKey(i28);
                int valueAt4 = indexOfKey3 < 0 ? ave.Zl[i28] : sparseIntArray.valueAt(indexOfKey3);
                int A3 = ave.A(P0, P02, valueAt4, o, valueAt4);
                if (A3 != valueAt4) {
                    sparseIntArray2.put(i28, A3);
                }
            }
            if (i23 != 0) {
                Color.colorToHSV(i15, P02);
                for (int i29 = ave.kb; i29 < ave.rb; i29++) {
                    int indexOfKey4 = sparseIntArray.indexOfKey(i29);
                    if (indexOfKey4 < 0) {
                        int i30 = ave.am.get(i29, -1);
                        if (i30 < 0 || sparseIntArray.get(i30, -1) < 0) {
                            valueAt2 = ave.Zl[i29];
                        }
                    } else {
                        valueAt2 = sparseIntArray.valueAt(indexOfKey4);
                    }
                    int A4 = ave.A(P0, P02, valueAt2, o, valueAt2);
                    if (A4 != valueAt2) {
                        sparseIntArray2.put(i29, A4);
                    }
                }
            }
        }
        if (i4 == 0 && (i6 = this.f) != 0) {
            int i31 = this.g;
            int i32 = this.e;
            if (i31 != 0) {
                int y02 = pm.y0(pm.y0(i32, i6), this.g);
                int i33 = this.h;
                if (i33 != 0) {
                    y02 = pm.y0(y02, i33);
                }
                i7 = pm.B(y02) > f ? i : i2;
            } else {
                i7 = ave.O1(i32, i6);
            }
            if (i7 != 0) {
                i10 = -14606047;
                i8 = -11184811;
                i9 = 1291845632;
            } else {
                i8 = -1118482;
                i9 = 1308622847;
                i10 = -1;
            }
            if (this.d == 0) {
                sparseIntArray2.put(ave.bc, i9);
                sparseIntArray2.put(ave.cc, i9);
                sparseIntArray2.put(ave.hc, i9);
                sparseIntArray2.put(ave.ic, i9);
                sparseIntArray2.put(ave.jc, i9);
                sparseIntArray2.put(ave.kc, i10);
                sparseIntArray2.put(ave.lc, i9);
                sparseIntArray2.put(ave.mc, i9);
                sparseIntArray2.put(ave.nc, i10);
                sparseIntArray2.put(ave.Sc, i10);
                sparseIntArray2.put(ave.Jb, i10);
                sparseIntArray2.put(ave.Kb, i10);
                sparseIntArray2.put(ave.Lb, i10);
                sparseIntArray2.put(ave.Mb, i10);
                sparseIntArray2.put(ave.Nb, i10);
                sparseIntArray2.put(ave.Rb, i10);
                sparseIntArray2.put(ave.Sb, i10);
                sparseIntArray2.put(ave.Gb, i10);
                sparseIntArray2.put(ave.Hb, i10);
                sparseIntArray2.put(ave.Ib, i10);
                sparseIntArray2.put(ave.Cb, i10);
                sparseIntArray2.put(ave.Db, i10);
                sparseIntArray2.put(ave.ec, i10);
                sparseIntArray2.put(ave.qc, i10);
                sparseIntArray2.put(ave.Tb, i10);
                sparseIntArray2.put(ave.Wb, i10);
                sparseIntArray2.put(ave.Xb, i10);
                sparseIntArray2.put(ave.ub, i10);
                sparseIntArray2.put(ave.vb, i10);
                sparseIntArray2.put(ave.wb, i10);
                sparseIntArray2.put(ave.xb, i10);
                sparseIntArray2.put(ave.yb, i10);
                sparseIntArray2.put(ave.zb, i10);
                sparseIntArray2.put(ave.Eb, i10);
                sparseIntArray2.put(ave.Fb, i10);
                sparseIntArray2.put(ave.dc, i10);
                sparseIntArray2.put(ave.Yb, i10);
                sparseIntArray2.put(ave.fc, i8);
                sparseIntArray2.put(ave.gc, i8);
                sparseIntArray2.put(ave.Ub, i8);
                sparseIntArray2.put(ave.Vb, i8);
                sparseIntArray2.put(ave.rc, i8);
                sparseIntArray2.put(ave.sc, i8);
                sparseIntArray2.put(ave.vc, i8);
                sparseIntArray2.put(ave.wc, i8);
                sparseIntArray2.put(ave.yc, i10);
                sparseIntArray2.put(ave.zc, i10);
                sparseIntArray2.put(ave.oc, this.e);
                sparseIntArray2.put(ave.pc, this.e);
                sparseIntArray2.put(ave.Ab, this.e);
                sparseIntArray2.put(ave.Bb, this.e);
            }
            sparseIntArray2.put(ave.Ob, i10);
            sparseIntArray2.put(ave.Pb, i10);
            sparseIntArray2.put(ave.Qb, i10);
            sparseIntArray2.put(ave.Qc, i10);
        }
        if (i4 != 0) {
            int i34 = ave.yc;
            if (pm.G0(-1, sparseIntArray2.indexOfKey(i34) >= 0 ? sparseIntArray2.get(i34) : i2) < 5000) {
                i4 = i2;
            }
        }
        int i35 = this.e;
        if (i35 != 0 && this.f != 0) {
            sparseIntArray2.put(ave.lb, i35);
            sparseIntArray2.put(ave.ob, this.f);
            int i36 = this.g;
            if (i36 != 0) {
                sparseIntArray2.put(ave.pb, i36);
                int i37 = this.h;
                if (i37 != 0) {
                    sparseIntArray2.put(ave.qb, i37);
                }
            }
            sparseIntArray2.put(ave.Lc, this.i ? 1 : 0);
        }
        long j = this.j;
        int i38 = (int) j;
        if (i38 != 0) {
            sparseIntArray2.put(ave.ye, i38);
        } else if (j != 0) {
            sparseIntArray2.delete(ave.ye);
        }
        long j2 = this.k;
        int i39 = (int) j2;
        if (i39 != 0) {
            sparseIntArray2.put(ave.ze, i39);
        } else if (j2 != 0) {
            sparseIntArray2.delete(ave.ze);
        }
        long j3 = this.l;
        int i40 = (int) j3;
        if (i40 != 0) {
            sparseIntArray2.put(ave.Ae, i40);
        } else if (j3 != 0) {
            sparseIntArray2.delete(ave.Ae);
        }
        long j4 = this.m;
        int i41 = (int) j4;
        if (i41 != 0) {
            sparseIntArray2.put(ave.Be, i41);
        } else if (j4 != 0) {
            sparseIntArray2.delete(ave.Be);
        }
        int i42 = this.n;
        if (i42 != 45) {
            sparseIntArray2.put(ave.Ce, i42);
        }
        int i43 = ave.lb;
        int i44 = sparseIntArray2.get(i43);
        if (i44 == 0) {
            i44 = ave.w0(sparseIntArray2, i43, null);
        }
        int i45 = ave.la;
        int i46 = sparseIntArray2.get(i45);
        if (i46 == 0) {
            i46 = ave.w0(sparseIntArray2, i45, null);
        }
        if (this.c != this.b.b0 || this.e != 0 || ((c1dVar = this.r) != null && c1dVar.emoticon != null)) {
            int c3 = c(sparseIntArray2, ave.Lb);
            if (this.b.o()) {
                int i47 = ave.ob;
                int a = sparseIntArray2.get(i47) == 0 ? i44 : a(sparseIntArray2, i43, i47, ave.pb, ave.qb);
                int c4 = c(sparseIntArray2, ave.Qc) | (-16777216);
                i5 = a | (-16777216);
                if (en2.h(c4) >= 0.5d) {
                    for (int i48 = i2; i48 < 20 && en2.g(c4, i5) < 4.5d; i48++) {
                        i5 = en2.f(0.04f, i5, -16777216) | (-16777216);
                    }
                }
            } else {
                i5 = i44 | (-16777216);
            }
            sparseIntArray2.put(ave.Fa, i5);
            int i49 = ave.Ga;
            int i50 = ave.dc;
            sparseIntArray2.put(i49, c(sparseIntArray2, i50));
            int i51 = ave.Ha;
            int c5 = c(sparseIntArray2, ave.wb);
            int c6 = c(sparseIntArray2, i50);
            int i52 = i3;
            float[] fArr = new float[i52];
            float[] fArr2 = new float[i52];
            en2.j(c5, fArr);
            en2.j(i5, fArr2);
            float abs = Math.abs(fArr[i2] - fArr2[i2]);
            float min2 = Math.min(abs, 360.0f - abs);
            if (fArr[i] >= 0.2f && fArr2[i] >= 0.12f && min2 >= 35.0f) {
                c5 = en2.p(c6, Math.min(ws7.d4, Math.round(Color.alpha(c6) * 1.35f)));
            }
            sparseIntArray2.put(i51, c5);
            sparseIntArray2.put(ave.Ja, c3);
            sparseIntArray2.put(ave.Ka, c(sparseIntArray2, ave.Nb));
            sparseIntArray2.put(ave.Ia, ave.q1(0.1f, c3));
            sparseIntArray2.put(ave.Va, c(sparseIntArray2, ave.qc));
            sparseIntArray2.put(ave.Wa, c(sparseIntArray2, ave.yc));
            sparseIntArray2.put(ave.Xa, c(sparseIntArray2, ave.Ab));
            sparseIntArray2.put(ave.Ya, c(sparseIntArray2, ave.rc));
            sparseIntArray2.put(ave.Za, c(sparseIntArray2, ave.tc));
            sparseIntArray2.put(ave.ab, c(sparseIntArray2, ave.dl));
            sparseIntArray2.put(ave.Sa, c(sparseIntArray2, ave.Dc));
        }
        c1d c1dVar2 = this.r;
        if (c1dVar2 != null && c1dVar2.emoticon != null && !o) {
            sparseIntArray2.delete(ave.sd);
            int a2 = a(sparseIntArray2, ave.ze, ave.Ae, ave.Be);
            if (a2 == 0) {
                a2 = a(sparseIntArray2, ave.ye);
            }
            if (a2 == 0) {
                a2 = this.c;
            }
            int b = b(i44, a2);
            sparseIntArray2.put(ave.Jc, b);
            sparseIntArray2.put(ave.Mc, b);
            sparseIntArray2.put(ave.mb, ave.s(i44, b));
            int b2 = b(i46, this.c);
            sparseIntArray2.put(ave.ma, b2);
            sparseIntArray2.put(ave.Oc, ave.s(i46, b2));
        }
        float[] fArr3 = this.A;
        if (!o) {
            sparseIntArray2.put(ave.fg, h(i46, this.c));
            sparseIntArray2.put(ave.Gc, h(i44, this.c));
            int i53 = ave.Hc;
            Color.colorToHSV(this.c, fArr3);
            float f3 = fArr3[i2];
            Color.colorToHSV(i44, fArr3);
            float f4 = fArr3[i];
            if (f4 > 0.0f) {
                float f5 = fArr3[i2];
                if (f5 > 45.0f) {
                }
                fArr3[i] = loa.y(f4, 0.6f, 1.0f, 0.0f);
                float f6 = fArr3[c];
                fArr3[c] = loa.z(f6, f6 <= 0.7f ? 0.25f : 0.125f, 1.0f, 0.0f);
                sparseIntArray2.put(i53, ave.s(i44, Color.HSVToColor(ws7.d4, fArr3)));
            }
            fArr3[i2] = f3;
            fArr3[i] = loa.y(f4, 0.6f, 1.0f, 0.0f);
            float f62 = fArr3[c];
            fArr3[c] = loa.z(f62, f62 <= 0.7f ? 0.25f : 0.125f, 1.0f, 0.0f);
            sparseIntArray2.put(i53, ave.s(i44, Color.HSVToColor(ws7.d4, fArr3)));
        }
        Color.colorToHSV(ave.w0(sparseIntArray2, ave.h6, null), fArr3);
        float f7 = fArr3[i2];
        sparseIntArray2.put(ave.Ic, f(i44, f7, o));
        sparseIntArray2.put(ave.hg, f(i46, f7, o));
        int i54 = ave.Rc;
        int i55 = sparseIntArray2.get(i54);
        if (i55 == 0) {
            i55 = ave.w0(sparseIntArray2, i54, null);
        }
        int i56 = ave.Sc;
        int i57 = sparseIntArray2.get(i56);
        if (i57 == 0) {
            i57 = ave.w0(sparseIntArray2, i56, null);
        }
        sparseIntArray2.put(ave.we, e(i55, i46, o));
        sparseIntArray2.put(ave.xc, e(i57, i44, o));
        int i58 = ave.A8;
        int i59 = sparseIntArray2.get(i58);
        if (i59 == 0) {
            i59 = ave.w0(sparseIntArray2, i58, null);
        }
        int i60 = i2;
        sparseIntArray2.put(ave.B8, Color.argb(Color.alpha(i59), Math.max(i60, Color.red(i59) - 10), Math.max(i60, Color.green(i59) - 10), Math.max(i60, Color.blue(i59) - 10)));
        int i61 = 64;
        if (o) {
            int i62 = ave.ob;
            if (sparseIntArray2.get(i62) != 0) {
                Color.colorToHSV(a(sparseIntArray2, i62, ave.pb, ave.qb), fArr3);
                fArr3[i] = Utilities.i(fArr3[i] + 0.1f, 1.0f, 0.0f);
                fArr3[c] = Utilities.i(fArr3[c] - 0.8f, 1.0f, 0.0f);
                sparseIntArray2.put(ave.Zk, Color.HSVToColor(64, fArr3));
                ave.f(sparseIntArray, sparseIntArray2, o);
                ave.e(sparseIntArray, sparseIntArray2, o);
                return i4 ^ 1;
            }
        }
        int i63 = ave.Zk;
        Color.colorToHSV(i44, fArr3);
        if (o) {
            fArr3[i] = Utilities.i(fArr3[i] - 0.08f, 1.0f, 0.0f);
            fArr3[c] = 0.03f;
        } else {
            float f8 = fArr3[i];
            if (f8 > 0.0f) {
                float f9 = fArr3[c];
                if (f9 < 1.0f && f9 > 0.0f) {
                    fArr3[i] = loa.y(f8, 0.28f, 1.0f, 0.0f);
                    fArr3[c] = loa.y(fArr3[c], -0.1f, 1.0f, 0.0f);
                    i61 = 32;
                }
            }
            fArr3[c] = loa.y(fArr3[c], -0.2f, 1.0f, 0.0f);
            i61 = 32;
        }
        sparseIntArray2.put(i63, Color.HSVToColor(i61, fArr3));
        ave.f(sparseIntArray, sparseIntArray2, o);
        ave.e(sparseIntArray, sparseIntArray2, o);
        return i4 ^ 1;
    }

    public final int e(int i, int i2, boolean z) {
        int f = en2.f(0.25f, i, i2);
        float[] fArr = this.A;
        Color.colorToHSV(f, fArr);
        fArr[1] = loa.z(fArr[1], 0.1f, 1.0f, 0.0f);
        fArr[2] = loa.y(fArr[2], z ? 0.1f : 0.0f, 1.0f, 0.0f);
        return Color.HSVToColor(51, fArr);
    }

    public final int f(int i, float f, boolean z) {
        if (z) {
            return 520093695;
        }
        float[] fArr = this.A;
        Color.colorToHSV(i, fArr);
        if (fArr[1] > 0.0f) {
            float f2 = fArr[2];
            if (f2 < 1.0f && f2 > 0.0f) {
                fArr[0] = o3i.a(fArr[0] + 0.22f, 0.0f, 1.0f);
                fArr[1] = o3i.a(fArr[1] - 0.35f, 0.0f, 1.0f);
                fArr[2] = o3i.a(fArr[2] - 0.65f, 0.0f, 1.0f);
                return Color.HSVToColor(90, fArr);
            }
        }
        fArr[0] = f;
        fArr[1] = 0.2f;
        fArr[2] = o3i.a(fArr[2] - 0.65f, 0.0f, 1.0f);
        return Color.HSVToColor(90, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (r3 < 85.0f) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(int i, int i2) {
        float[] fArr = this.A;
        Color.colorToHSV(i2, fArr);
        float f = fArr[0];
        Color.colorToHSV(i, fArr);
        float f2 = fArr[1];
        if (f2 > 0.0f) {
            float f3 = fArr[0];
            if (f3 > 45.0f) {
            }
            fArr[1] = loa.y(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
            fArr[2] = loa.z(fArr[2], 0.15f, 1.0f, 0.0f);
            return Color.HSVToColor(80, fArr);
        }
        fArr[0] = f;
        fArr[1] = loa.y(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
        fArr[2] = loa.z(fArr[2], 0.15f, 1.0f, 0.0f);
        return Color.HSVToColor(80, fArr);
    }
}
