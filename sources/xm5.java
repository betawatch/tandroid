// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xm5 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final yja o;

    public xm5(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, yja yjaVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = yjaVar;
    }

    public static xm5 a(m88 m88Var, boolean z, yja yjaVar) {
        boolean z2;
        p40 h;
        int i;
        int i2 = 4;
        try {
            if (z) {
                m88Var.O(4);
            } else {
                m88Var.O(21);
            }
            int A = m88Var.A() & 3;
            int A2 = m88Var.A();
            int i3 = m88Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= A2) {
                    break;
                }
                m88Var.O(1);
                int H = m88Var.H();
                for (int i7 = 0; i7 < H; i7++) {
                    int H2 = m88Var.H();
                    i6 += H2 + 4;
                    m88Var.O(H2);
                }
                i5++;
            }
            m88Var.N(i3);
            byte[] bArr = new byte[i6];
            yja yjaVar2 = yjaVar;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String str = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < A2) {
                int A3 = m88Var.A() & 63;
                int H3 = m88Var.H();
                int i20 = i4;
                yja yjaVar3 = yjaVar2;
                while (i20 < H3) {
                    boolean z3 = z2;
                    int H4 = m88Var.H();
                    int i21 = A;
                    System.arraycopy(eud.a, i4, bArr, i19, i2);
                    int i22 = i19 + 4;
                    System.arraycopy(m88Var.a, m88Var.b, bArr, i22, H4);
                    if (A3 == 32 && i20 == 0) {
                        yjaVar3 = eud.j(i22, i22 + H4, bArr);
                    } else {
                        if (A3 == 33 && i20 == 0) {
                            ur7 i23 = eud.i(bArr, i22, i22 + H4, yjaVar3);
                            i8 = i23.a + 1;
                            i9 = i23.g;
                            int i24 = i23.h;
                            i11 = i23.c + 8;
                            i12 = i23.d + 8;
                            int i25 = i23.k;
                            i10 = i24;
                            int i26 = i23.l;
                            int i27 = i23.m;
                            float f2 = i23.i;
                            int i28 = i23.j;
                            rr7 rr7Var = i23.b;
                            if (rr7Var != null) {
                                i = i28;
                                str = bn2.a(rr7Var.a, rr7Var.c, rr7Var.d, rr7Var.f, rr7Var.b, rr7Var.e);
                            } else {
                                i = i28;
                            }
                            i17 = i;
                            f = f2;
                            i15 = i27;
                            i14 = i26;
                            i13 = i25;
                        } else if (A3 == 39 && i20 == 0 && (h = eud.h(i22, i22 + H4, bArr)) != null && yjaVar3 != null) {
                            i4 = 0;
                            i16 = h.a == ((qr7) ((lv5) yjaVar3.b).get(0)).b ? 4 : 5;
                        }
                        i4 = 0;
                    }
                    i19 = i22 + H4;
                    m88Var.O(H4);
                    i20++;
                    z2 = z3;
                    A = i21;
                    i2 = 4;
                }
                i18++;
                yjaVar2 = yjaVar3;
                i2 = 4;
            }
            return new xm5(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), A + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, str, yjaVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw p88.a("Error parsing".concat(z ? "L-HEVC config" : "HEVC config"), e);
        }
    }
}
