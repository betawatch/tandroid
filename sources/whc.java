// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class whc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final whc[] f = a();
    public final byte a;
    public final int[] b;
    public final tod[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public whc(int i, int[] iArr, tod... todVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = todVarArr;
        tod todVar = todVarArr[0];
        byte b = todVar.a;
        int i2 = 0;
        for (vhc vhcVar : (vhc[]) todVar.b) {
            i2 += (vhcVar.b + b) * vhcVar.a;
        }
        this.d = i2;
    }

    public static whc[] a() {
        int i = 10;
        whc whcVar = new whc(1, new int[0], new tod(7, new vhc[]{new vhc(1, 19)}), new tod(i, new vhc[]{new vhc(1, 16)}), new tod(13, new vhc[]{new vhc(1, 13)}), new tod(17, new vhc[]{new vhc(1, 9)}));
        int i2 = 22;
        whc whcVar2 = new whc(2, new int[]{6, 18}, new tod(i, new vhc[]{new vhc(1, 34)}), new tod(16, new vhc[]{new vhc(1, 28)}), new tod(i2, new vhc[]{new vhc(1, 22)}), new tod(28, new vhc[]{new vhc(1, 16)}));
        int i3 = 26;
        whc whcVar3 = new whc(3, new int[]{6, 22}, new tod(15, new vhc[]{new vhc(1, 55)}), new tod(i3, new vhc[]{new vhc(1, 44)}), new tod(18, new vhc[]{new vhc(2, 17)}), new tod(i2, new vhc[]{new vhc(2, 13)}));
        whc whcVar4 = new whc(4, new int[]{6, 26}, new tod(20, new vhc[]{new vhc(1, 80)}), new tod(18, new vhc[]{new vhc(2, 32)}), new tod(i3, new vhc[]{new vhc(2, 24)}), new tod(16, new vhc[]{new vhc(4, 9)}));
        whc whcVar5 = new whc(5, new int[]{6, 30}, new tod(i3, new vhc[]{new vhc(1, lq7.s1)}), new tod(24, new vhc[]{new vhc(2, 43)}), new tod(18, new vhc[]{new vhc(2, 15), new vhc(2, 16)}), new tod(22, new vhc[]{new vhc(2, 11), new vhc(2, 12)}));
        whc whcVar6 = new whc(6, new int[]{6, 34}, new tod(18, new vhc[]{new vhc(2, 68)}), new tod(16, new vhc[]{new vhc(4, 27)}), new tod(24, new vhc[]{new vhc(4, 19)}), new tod(28, new vhc[]{new vhc(4, 15)}));
        whc whcVar7 = new whc(7, new int[]{6, 22, 38}, new tod(20, new vhc[]{new vhc(2, 78)}), new tod(18, new vhc[]{new vhc(4, 31)}), new tod(18, new vhc[]{new vhc(2, 14), new vhc(4, 15)}), new tod(26, new vhc[]{new vhc(4, 13), new vhc(1, 14)}));
        int i4 = 22;
        whc whcVar8 = new whc(8, new int[]{6, 24, 42}, new tod(24, new vhc[]{new vhc(2, 97)}), new tod(i4, new vhc[]{new vhc(2, 38), new vhc(2, 39)}), new tod(i4, new vhc[]{new vhc(4, 18), new vhc(2, 19)}), new tod(26, new vhc[]{new vhc(4, 14), new vhc(2, 15)}));
        whc whcVar9 = new whc(9, new int[]{6, 26, 46}, new tod(30, new vhc[]{new vhc(2, lq7.A1)}), new tod(22, new vhc[]{new vhc(3, 36), new vhc(2, 37)}), new tod(20, new vhc[]{new vhc(4, 16), new vhc(4, 17)}), new tod(24, new vhc[]{new vhc(4, 12), new vhc(4, 13)}));
        whc whcVar10 = new whc(10, new int[]{6, 28, 50}, new tod(18, new vhc[]{new vhc(2, 68), new vhc(2, 69)}), new tod(26, new vhc[]{new vhc(4, 43), new vhc(1, 44)}), new tod(24, new vhc[]{new vhc(6, 19), new vhc(2, 20)}), new tod(28, new vhc[]{new vhc(6, 15), new vhc(2, 16)}));
        whc whcVar11 = new whc(11, new int[]{6, 30, 54}, new tod(20, new vhc[]{new vhc(4, 81)}), new tod(30, new vhc[]{new vhc(1, 50), new vhc(4, 51)}), new tod(28, new vhc[]{new vhc(4, 22), new vhc(4, 23)}), new tod(24, new vhc[]{new vhc(3, 12), new vhc(8, 13)}));
        whc whcVar12 = new whc(12, new int[]{6, 32, 58}, new tod(24, new vhc[]{new vhc(2, 92), new vhc(2, 93)}), new tod(22, new vhc[]{new vhc(6, 36), new vhc(2, 37)}), new tod(26, new vhc[]{new vhc(4, 20), new vhc(6, 21)}), new tod(28, new vhc[]{new vhc(7, 14), new vhc(4, 15)}));
        whc whcVar13 = new whc(13, new int[]{6, 34, 62}, new tod(26, new vhc[]{new vhc(4, lq7.r1)}), new tod(22, new vhc[]{new vhc(8, 37), new vhc(1, 38)}), new tod(24, new vhc[]{new vhc(8, 20), new vhc(4, 21)}), new tod(22, new vhc[]{new vhc(12, 11), new vhc(4, 12)}));
        whc whcVar14 = new whc(14, new int[]{6, 26, 46, 66}, new tod(30, new vhc[]{new vhc(3, lq7.z1), new vhc(1, lq7.A1)}), new tod(24, new vhc[]{new vhc(4, 40), new vhc(5, 41)}), new tod(20, new vhc[]{new vhc(11, 16), new vhc(5, 17)}), new tod(24, new vhc[]{new vhc(11, 12), new vhc(5, 13)}));
        whc whcVar15 = new whc(15, new int[]{6, 26, 48, 70}, new tod(22, new vhc[]{new vhc(5, 87), new vhc(1, 88)}), new tod(24, new vhc[]{new vhc(5, 41), new vhc(5, 42)}), new tod(30, new vhc[]{new vhc(5, 24), new vhc(7, 25)}), new tod(24, new vhc[]{new vhc(11, 12), new vhc(7, 13)}));
        whc whcVar16 = new whc(16, new int[]{6, 26, 50, 74}, new tod(24, new vhc[]{new vhc(5, 98), new vhc(1, 99)}), new tod(28, new vhc[]{new vhc(7, 45), new vhc(3, 46)}), new tod(24, new vhc[]{new vhc(15, 19), new vhc(2, 20)}), new tod(30, new vhc[]{new vhc(3, 15), new vhc(13, 16)}));
        whc whcVar17 = new whc(17, new int[]{6, 30, 54, 78}, new tod(28, new vhc[]{new vhc(1, lq7.r1), new vhc(5, lq7.s1)}), new tod(28, new vhc[]{new vhc(10, 46), new vhc(1, 47)}), new tod(28, new vhc[]{new vhc(1, 22), new vhc(15, 23)}), new tod(28, new vhc[]{new vhc(2, 14), new vhc(17, 15)}));
        whc whcVar18 = new whc(18, new int[]{6, 30, 56, 82}, new tod(30, new vhc[]{new vhc(5, lq7.E1), new vhc(1, 121)}), new tod(26, new vhc[]{new vhc(9, 43), new vhc(4, 44)}), new tod(28, new vhc[]{new vhc(17, 22), new vhc(1, 23)}), new tod(28, new vhc[]{new vhc(2, 14), new vhc(19, 15)}));
        whc whcVar19 = new whc(19, new int[]{6, 30, 58, 86}, new tod(28, new vhc[]{new vhc(3, lq7.x1), new vhc(4, lq7.y1)}), new tod(26, new vhc[]{new vhc(3, 44), new vhc(11, 45)}), new tod(26, new vhc[]{new vhc(17, 21), new vhc(4, 22)}), new tod(26, new vhc[]{new vhc(9, 13), new vhc(16, 14)}));
        int i5 = 28;
        whc whcVar20 = new whc(20, new int[]{6, 34, 62, 90}, new tod(28, new vhc[]{new vhc(3, lq7.r1), new vhc(5, lq7.s1)}), new tod(26, new vhc[]{new vhc(3, 41), new vhc(13, 42)}), new tod(30, new vhc[]{new vhc(15, 24), new vhc(5, 25)}), new tod(i5, new vhc[]{new vhc(15, 15), new vhc(10, 16)}));
        whc whcVar21 = new whc(21, new int[]{6, 28, 50, 72, 94}, new tod(i5, new vhc[]{new vhc(4, lq7.A1), new vhc(4, lq7.B1)}), new tod(26, new vhc[]{new vhc(17, 42)}), new tod(28, new vhc[]{new vhc(17, 22), new vhc(6, 23)}), new tod(30, new vhc[]{new vhc(19, 16), new vhc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new whc[]{whcVar, whcVar2, whcVar3, whcVar4, whcVar5, whcVar6, whcVar7, whcVar8, whcVar9, whcVar10, whcVar11, whcVar12, whcVar13, whcVar14, whcVar15, whcVar16, whcVar17, whcVar18, whcVar19, whcVar20, whcVar21, new whc(22, new int[]{6, 26, 50, 74, 98}, new tod(i6, new vhc[]{new vhc(2, lq7.v1), new vhc(7, lq7.w1)}), new tod(i6, new vhc[]{new vhc(17, 46)}), new tod(30, new vhc[]{new vhc(7, 24), new vhc(16, 25)}), new tod(24, new vhc[]{new vhc(34, 13)})), new whc(23, new int[]{6, 30, 54, 78, lq7.m1}, new tod(30, new vhc[]{new vhc(4, 121), new vhc(5, lq7.F1)}), new tod(28, new vhc[]{new vhc(4, 47), new vhc(14, 48)}), new tod(30, new vhc[]{new vhc(11, 24), new vhc(14, 25)}), new tod(30, new vhc[]{new vhc(16, 15), new vhc(14, 16)})), new whc(24, new int[]{6, 28, 54, 80, lq7.q1}, new tod(30, new vhc[]{new vhc(6, lq7.B1), new vhc(4, lq7.C1)}), new tod(28, new vhc[]{new vhc(6, 45), new vhc(14, 46)}), new tod(30, new vhc[]{new vhc(11, 24), new vhc(16, 25)}), new tod(30, new vhc[]{new vhc(30, 16), new vhc(2, 17)})), new whc(25, new int[]{6, 32, 58, 84, lq7.u1}, new tod(26, new vhc[]{new vhc(8, lq7.q1), new vhc(4, lq7.r1)}), new tod(28, new vhc[]{new vhc(8, 47), new vhc(13, 48)}), new tod(30, new vhc[]{new vhc(7, 24), new vhc(22, 25)}), new tod(30, new vhc[]{new vhc(22, 15), new vhc(13, 16)})), new whc(26, new int[]{6, 30, 58, 86, lq7.y1}, new tod(i7, new vhc[]{new vhc(10, lq7.y1), new vhc(2, lq7.z1)}), new tod(i7, new vhc[]{new vhc(19, 46), new vhc(4, 47)}), new tod(28, new vhc[]{new vhc(28, 22), new vhc(6, 23)}), new tod(30, new vhc[]{new vhc(33, 16), new vhc(4, 17)})), new whc(27, new int[]{6, 34, 62, 90, lq7.C1}, new tod(30, new vhc[]{new vhc(8, lq7.F1), new vhc(4, lq7.G1)}), new tod(28, new vhc[]{new vhc(22, 45), new vhc(3, 46)}), new tod(30, new vhc[]{new vhc(8, 23), new vhc(26, 24)}), new tod(30, new vhc[]{new vhc(12, 15), new vhc(28, 16)})), new whc(28, new int[]{6, 26, 50, 74, 98, lq7.F1}, new tod(30, new vhc[]{new vhc(3, lq7.B1), new vhc(10, lq7.C1)}), new tod(28, new vhc[]{new vhc(3, 45), new vhc(23, 46)}), new tod(30, new vhc[]{new vhc(4, 24), new vhc(31, 25)}), new tod(30, new vhc[]{new vhc(11, 15), new vhc(31, 16)})), new whc(29, new int[]{6, 30, 54, 78, lq7.m1, lq7.J1}, new tod(30, new vhc[]{new vhc(7, lq7.A1), new vhc(7, lq7.B1)}), new tod(28, new vhc[]{new vhc(21, 45), new vhc(7, 46)}), new tod(30, new vhc[]{new vhc(1, 23), new vhc(37, 24)}), new tod(30, new vhc[]{new vhc(19, 15), new vhc(26, 16)})), new whc(30, new int[]{6, 26, 52, 78, lq7.o1, lq7.N1}, new tod(30, new vhc[]{new vhc(5, lq7.z1), new vhc(10, lq7.A1)}), new tod(28, new vhc[]{new vhc(19, 47), new vhc(10, 48)}), new tod(30, new vhc[]{new vhc(15, 24), new vhc(25, 25)}), new tod(30, new vhc[]{new vhc(23, 15), new vhc(25, 16)})), new whc(31, new int[]{6, 30, 56, 82, lq7.s1, 134}, new tod(30, new vhc[]{new vhc(13, lq7.z1), new vhc(3, lq7.A1)}), new tod(28, new vhc[]{new vhc(2, 46), new vhc(29, 47)}), new tod(30, new vhc[]{new vhc(42, 24), new vhc(1, 25)}), new tod(30, new vhc[]{new vhc(23, 15), new vhc(28, 16)})), new whc(32, new int[]{6, 34, 60, 86, lq7.w1, lq7.T1}, new tod(30, new vhc[]{new vhc(17, lq7.z1)}), new tod(28, new vhc[]{new vhc(10, 46), new vhc(23, 47)}), new tod(30, new vhc[]{new vhc(10, 24), new vhc(35, 25)}), new tod(30, new vhc[]{new vhc(19, 15), new vhc(35, 16)})), new whc(33, new int[]{6, 30, 58, 86, lq7.y1, lq7.X1}, new tod(30, new vhc[]{new vhc(17, lq7.z1), new vhc(1, lq7.A1)}), new tod(28, new vhc[]{new vhc(14, 46), new vhc(21, 47)}), new tod(30, new vhc[]{new vhc(29, 24), new vhc(19, 25)}), new tod(30, new vhc[]{new vhc(11, 15), new vhc(46, 16)})), new whc(34, new int[]{6, 34, 62, 90, lq7.C1, lq7.b2}, new tod(30, new vhc[]{new vhc(13, lq7.z1), new vhc(6, lq7.A1)}), new tod(28, new vhc[]{new vhc(14, 46), new vhc(23, 47)}), new tod(30, new vhc[]{new vhc(44, 24), new vhc(7, 25)}), new tod(30, new vhc[]{new vhc(59, 16), new vhc(1, 17)})), new whc(35, new int[]{6, 30, 54, 78, lq7.m1, lq7.J1, lq7.f2}, new tod(30, new vhc[]{new vhc(12, 121), new vhc(7, lq7.F1)}), new tod(28, new vhc[]{new vhc(12, 47), new vhc(26, 48)}), new tod(30, new vhc[]{new vhc(39, 24), new vhc(14, 25)}), new tod(30, new vhc[]{new vhc(22, 15), new vhc(41, 16)})), new whc(36, new int[]{6, 24, 50, 76, lq7.m1, 128, lq7.j2}, new tod(30, new vhc[]{new vhc(6, 121), new vhc(14, lq7.F1)}), new tod(28, new vhc[]{new vhc(6, 47), new vhc(34, 48)}), new tod(30, new vhc[]{new vhc(46, 24), new vhc(10, 25)}), new tod(30, new vhc[]{new vhc(2, 15), new vhc(64, 16)})), new whc(37, new int[]{6, 28, 54, 80, lq7.q1, lq7.P1, lq7.n2}, new tod(30, new vhc[]{new vhc(17, lq7.F1), new vhc(4, lq7.G1)}), new tod(28, new vhc[]{new vhc(29, 46), new vhc(14, 47)}), new tod(30, new vhc[]{new vhc(49, 24), new vhc(10, 25)}), new tod(30, new vhc[]{new vhc(24, 15), new vhc(46, 16)})), new whc(38, new int[]{6, 32, 58, 84, lq7.u1, lq7.R1, lq7.r2}, new tod(30, new vhc[]{new vhc(4, lq7.F1), new vhc(18, lq7.G1)}), new tod(28, new vhc[]{new vhc(13, 46), new vhc(32, 47)}), new tod(30, new vhc[]{new vhc(48, 24), new vhc(14, 25)}), new tod(30, new vhc[]{new vhc(42, 15), new vhc(32, 16)})), new whc(39, new int[]{6, 26, 54, 82, lq7.u1, lq7.T1, lq7.v2}, new tod(30, new vhc[]{new vhc(20, lq7.B1), new vhc(4, lq7.C1)}), new tod(28, new vhc[]{new vhc(40, 47), new vhc(7, 48)}), new tod(30, new vhc[]{new vhc(43, 24), new vhc(22, 25)}), new tod(30, new vhc[]{new vhc(10, 15), new vhc(67, 16)})), new whc(40, new int[]{6, 30, 58, 86, lq7.y1, lq7.X1, lq7.z2}, new tod(30, new vhc[]{new vhc(19, lq7.C1), new vhc(6, lq7.D1)}), new tod(28, new vhc[]{new vhc(18, 47), new vhc(31, 48)}), new tod(30, new vhc[]{new vhc(34, 24), new vhc(34, 25)}), new tod(30, new vhc[]{new vhc(20, 15), new vhc(61, 16)}))};
    }

    public static whc b(int i) {
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i3 = 0;
        for (int i4 = 0; i4 < 34; i4++) {
            int i5 = e[i4];
            if (i5 == i) {
                return c(i4 + 7);
            }
            int bitCount = Integer.bitCount(i5 ^ i);
            if (bitCount < i2) {
                i3 = i4 + 7;
                i2 = bitCount;
            }
        }
        if (i2 <= 3) {
            return c(i3);
        }
        return null;
    }

    public static whc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        vd8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
