// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vzc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final vzc[] f = a();
    public final byte a;
    public final int[] b;
    public final e8e[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public vzc(int i, int[] iArr, e8e... e8eVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = e8eVarArr;
        e8e e8eVar = e8eVarArr[0];
        byte b = e8eVar.a;
        int i2 = 0;
        for (uzc uzcVar : (uzc[]) e8eVar.b) {
            i2 += (uzcVar.b + b) * uzcVar.a;
        }
        this.d = i2;
    }

    public static vzc[] a() {
        int i = 10;
        vzc vzcVar = new vzc(1, new int[0], new e8e(7, new uzc[]{new uzc(1, 19)}), new e8e(i, new uzc[]{new uzc(1, 16)}), new e8e(13, new uzc[]{new uzc(1, 13)}), new e8e(17, new uzc[]{new uzc(1, 9)}));
        int i2 = 22;
        vzc vzcVar2 = new vzc(2, new int[]{6, 18}, new e8e(i, new uzc[]{new uzc(1, 34)}), new e8e(16, new uzc[]{new uzc(1, 28)}), new e8e(i2, new uzc[]{new uzc(1, 22)}), new e8e(28, new uzc[]{new uzc(1, 16)}));
        int i3 = 26;
        vzc vzcVar3 = new vzc(3, new int[]{6, 22}, new e8e(15, new uzc[]{new uzc(1, 55)}), new e8e(i3, new uzc[]{new uzc(1, 44)}), new e8e(18, new uzc[]{new uzc(2, 17)}), new e8e(i2, new uzc[]{new uzc(2, 13)}));
        vzc vzcVar4 = new vzc(4, new int[]{6, 26}, new e8e(20, new uzc[]{new uzc(1, 80)}), new e8e(18, new uzc[]{new uzc(2, 32)}), new e8e(i3, new uzc[]{new uzc(2, 24)}), new e8e(16, new uzc[]{new uzc(4, 9)}));
        vzc vzcVar5 = new vzc(5, new int[]{6, 30}, new e8e(i3, new uzc[]{new uzc(1, j38.s1)}), new e8e(24, new uzc[]{new uzc(2, 43)}), new e8e(18, new uzc[]{new uzc(2, 15), new uzc(2, 16)}), new e8e(22, new uzc[]{new uzc(2, 11), new uzc(2, 12)}));
        vzc vzcVar6 = new vzc(6, new int[]{6, 34}, new e8e(18, new uzc[]{new uzc(2, 68)}), new e8e(16, new uzc[]{new uzc(4, 27)}), new e8e(24, new uzc[]{new uzc(4, 19)}), new e8e(28, new uzc[]{new uzc(4, 15)}));
        vzc vzcVar7 = new vzc(7, new int[]{6, 22, 38}, new e8e(20, new uzc[]{new uzc(2, 78)}), new e8e(18, new uzc[]{new uzc(4, 31)}), new e8e(18, new uzc[]{new uzc(2, 14), new uzc(4, 15)}), new e8e(26, new uzc[]{new uzc(4, 13), new uzc(1, 14)}));
        int i4 = 22;
        vzc vzcVar8 = new vzc(8, new int[]{6, 24, 42}, new e8e(24, new uzc[]{new uzc(2, 97)}), new e8e(i4, new uzc[]{new uzc(2, 38), new uzc(2, 39)}), new e8e(i4, new uzc[]{new uzc(4, 18), new uzc(2, 19)}), new e8e(26, new uzc[]{new uzc(4, 14), new uzc(2, 15)}));
        vzc vzcVar9 = new vzc(9, new int[]{6, 26, 46}, new e8e(30, new uzc[]{new uzc(2, j38.A1)}), new e8e(22, new uzc[]{new uzc(3, 36), new uzc(2, 37)}), new e8e(20, new uzc[]{new uzc(4, 16), new uzc(4, 17)}), new e8e(24, new uzc[]{new uzc(4, 12), new uzc(4, 13)}));
        vzc vzcVar10 = new vzc(10, new int[]{6, 28, 50}, new e8e(18, new uzc[]{new uzc(2, 68), new uzc(2, 69)}), new e8e(26, new uzc[]{new uzc(4, 43), new uzc(1, 44)}), new e8e(24, new uzc[]{new uzc(6, 19), new uzc(2, 20)}), new e8e(28, new uzc[]{new uzc(6, 15), new uzc(2, 16)}));
        vzc vzcVar11 = new vzc(11, new int[]{6, 30, 54}, new e8e(20, new uzc[]{new uzc(4, 81)}), new e8e(30, new uzc[]{new uzc(1, 50), new uzc(4, 51)}), new e8e(28, new uzc[]{new uzc(4, 22), new uzc(4, 23)}), new e8e(24, new uzc[]{new uzc(3, 12), new uzc(8, 13)}));
        vzc vzcVar12 = new vzc(12, new int[]{6, 32, 58}, new e8e(24, new uzc[]{new uzc(2, 92), new uzc(2, 93)}), new e8e(22, new uzc[]{new uzc(6, 36), new uzc(2, 37)}), new e8e(26, new uzc[]{new uzc(4, 20), new uzc(6, 21)}), new e8e(28, new uzc[]{new uzc(7, 14), new uzc(4, 15)}));
        vzc vzcVar13 = new vzc(13, new int[]{6, 34, 62}, new e8e(26, new uzc[]{new uzc(4, j38.r1)}), new e8e(22, new uzc[]{new uzc(8, 37), new uzc(1, 38)}), new e8e(24, new uzc[]{new uzc(8, 20), new uzc(4, 21)}), new e8e(22, new uzc[]{new uzc(12, 11), new uzc(4, 12)}));
        vzc vzcVar14 = new vzc(14, new int[]{6, 26, 46, 66}, new e8e(30, new uzc[]{new uzc(3, j38.z1), new uzc(1, j38.A1)}), new e8e(24, new uzc[]{new uzc(4, 40), new uzc(5, 41)}), new e8e(20, new uzc[]{new uzc(11, 16), new uzc(5, 17)}), new e8e(24, new uzc[]{new uzc(11, 12), new uzc(5, 13)}));
        vzc vzcVar15 = new vzc(15, new int[]{6, 26, 48, 70}, new e8e(22, new uzc[]{new uzc(5, 87), new uzc(1, 88)}), new e8e(24, new uzc[]{new uzc(5, 41), new uzc(5, 42)}), new e8e(30, new uzc[]{new uzc(5, 24), new uzc(7, 25)}), new e8e(24, new uzc[]{new uzc(11, 12), new uzc(7, 13)}));
        vzc vzcVar16 = new vzc(16, new int[]{6, 26, 50, 74}, new e8e(24, new uzc[]{new uzc(5, 98), new uzc(1, 99)}), new e8e(28, new uzc[]{new uzc(7, 45), new uzc(3, 46)}), new e8e(24, new uzc[]{new uzc(15, 19), new uzc(2, 20)}), new e8e(30, new uzc[]{new uzc(3, 15), new uzc(13, 16)}));
        vzc vzcVar17 = new vzc(17, new int[]{6, 30, 54, 78}, new e8e(28, new uzc[]{new uzc(1, j38.r1), new uzc(5, j38.s1)}), new e8e(28, new uzc[]{new uzc(10, 46), new uzc(1, 47)}), new e8e(28, new uzc[]{new uzc(1, 22), new uzc(15, 23)}), new e8e(28, new uzc[]{new uzc(2, 14), new uzc(17, 15)}));
        vzc vzcVar18 = new vzc(18, new int[]{6, 30, 56, 82}, new e8e(30, new uzc[]{new uzc(5, j38.E1), new uzc(1, j38.F1)}), new e8e(26, new uzc[]{new uzc(9, 43), new uzc(4, 44)}), new e8e(28, new uzc[]{new uzc(17, 22), new uzc(1, 23)}), new e8e(28, new uzc[]{new uzc(2, 14), new uzc(19, 15)}));
        vzc vzcVar19 = new vzc(19, new int[]{6, 30, 58, 86}, new e8e(28, new uzc[]{new uzc(3, j38.x1), new uzc(4, j38.y1)}), new e8e(26, new uzc[]{new uzc(3, 44), new uzc(11, 45)}), new e8e(26, new uzc[]{new uzc(17, 21), new uzc(4, 22)}), new e8e(26, new uzc[]{new uzc(9, 13), new uzc(16, 14)}));
        int i5 = 28;
        vzc vzcVar20 = new vzc(20, new int[]{6, 34, 62, 90}, new e8e(28, new uzc[]{new uzc(3, j38.r1), new uzc(5, j38.s1)}), new e8e(26, new uzc[]{new uzc(3, 41), new uzc(13, 42)}), new e8e(30, new uzc[]{new uzc(15, 24), new uzc(5, 25)}), new e8e(i5, new uzc[]{new uzc(15, 15), new uzc(10, 16)}));
        vzc vzcVar21 = new vzc(21, new int[]{6, 28, 50, 72, 94}, new e8e(i5, new uzc[]{new uzc(4, j38.A1), new uzc(4, j38.B1)}), new e8e(26, new uzc[]{new uzc(17, 42)}), new e8e(28, new uzc[]{new uzc(17, 22), new uzc(6, 23)}), new e8e(30, new uzc[]{new uzc(19, 16), new uzc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new vzc[]{vzcVar, vzcVar2, vzcVar3, vzcVar4, vzcVar5, vzcVar6, vzcVar7, vzcVar8, vzcVar9, vzcVar10, vzcVar11, vzcVar12, vzcVar13, vzcVar14, vzcVar15, vzcVar16, vzcVar17, vzcVar18, vzcVar19, vzcVar20, vzcVar21, new vzc(22, new int[]{6, 26, 50, 74, 98}, new e8e(i6, new uzc[]{new uzc(2, j38.v1), new uzc(7, j38.w1)}), new e8e(i6, new uzc[]{new uzc(17, 46)}), new e8e(30, new uzc[]{new uzc(7, 24), new uzc(16, 25)}), new e8e(24, new uzc[]{new uzc(34, 13)})), new vzc(23, new int[]{6, 30, 54, 78, j38.m1}, new e8e(30, new uzc[]{new uzc(4, j38.F1), new uzc(5, j38.G1)}), new e8e(28, new uzc[]{new uzc(4, 47), new uzc(14, 48)}), new e8e(30, new uzc[]{new uzc(11, 24), new uzc(14, 25)}), new e8e(30, new uzc[]{new uzc(16, 15), new uzc(14, 16)})), new vzc(24, new int[]{6, 28, 54, 80, j38.q1}, new e8e(30, new uzc[]{new uzc(6, j38.B1), new uzc(4, j38.C1)}), new e8e(28, new uzc[]{new uzc(6, 45), new uzc(14, 46)}), new e8e(30, new uzc[]{new uzc(11, 24), new uzc(16, 25)}), new e8e(30, new uzc[]{new uzc(30, 16), new uzc(2, 17)})), new vzc(25, new int[]{6, 32, 58, 84, j38.u1}, new e8e(26, new uzc[]{new uzc(8, j38.q1), new uzc(4, j38.r1)}), new e8e(28, new uzc[]{new uzc(8, 47), new uzc(13, 48)}), new e8e(30, new uzc[]{new uzc(7, 24), new uzc(22, 25)}), new e8e(30, new uzc[]{new uzc(22, 15), new uzc(13, 16)})), new vzc(26, new int[]{6, 30, 58, 86, j38.y1}, new e8e(i7, new uzc[]{new uzc(10, j38.y1), new uzc(2, j38.z1)}), new e8e(i7, new uzc[]{new uzc(19, 46), new uzc(4, 47)}), new e8e(28, new uzc[]{new uzc(28, 22), new uzc(6, 23)}), new e8e(30, new uzc[]{new uzc(33, 16), new uzc(4, 17)})), new vzc(27, new int[]{6, 34, 62, 90, j38.C1}, new e8e(30, new uzc[]{new uzc(8, j38.G1), new uzc(4, 123)}), new e8e(28, new uzc[]{new uzc(22, 45), new uzc(3, 46)}), new e8e(30, new uzc[]{new uzc(8, 23), new uzc(26, 24)}), new e8e(30, new uzc[]{new uzc(12, 15), new uzc(28, 16)})), new vzc(28, new int[]{6, 26, 50, 74, 98, j38.G1}, new e8e(30, new uzc[]{new uzc(3, j38.B1), new uzc(10, j38.C1)}), new e8e(28, new uzc[]{new uzc(3, 45), new uzc(23, 46)}), new e8e(30, new uzc[]{new uzc(4, 24), new uzc(31, 25)}), new e8e(30, new uzc[]{new uzc(11, 15), new uzc(31, 16)})), new vzc(29, new int[]{6, 30, 54, 78, j38.m1, j38.J1}, new e8e(30, new uzc[]{new uzc(7, j38.A1), new uzc(7, j38.B1)}), new e8e(28, new uzc[]{new uzc(21, 45), new uzc(7, 46)}), new e8e(30, new uzc[]{new uzc(1, 23), new uzc(37, 24)}), new e8e(30, new uzc[]{new uzc(19, 15), new uzc(26, 16)})), new vzc(30, new int[]{6, 26, 52, 78, j38.o1, j38.N1}, new e8e(30, new uzc[]{new uzc(5, j38.z1), new uzc(10, j38.A1)}), new e8e(28, new uzc[]{new uzc(19, 47), new uzc(10, 48)}), new e8e(30, new uzc[]{new uzc(15, 24), new uzc(25, 25)}), new e8e(30, new uzc[]{new uzc(23, 15), new uzc(25, 16)})), new vzc(31, new int[]{6, 30, 56, 82, j38.s1, j38.R1}, new e8e(30, new uzc[]{new uzc(13, j38.z1), new uzc(3, j38.A1)}), new e8e(28, new uzc[]{new uzc(2, 46), new uzc(29, 47)}), new e8e(30, new uzc[]{new uzc(42, 24), new uzc(1, 25)}), new e8e(30, new uzc[]{new uzc(23, 15), new uzc(28, 16)})), new vzc(32, new int[]{6, 34, 60, 86, j38.w1, j38.T1}, new e8e(30, new uzc[]{new uzc(17, j38.z1)}), new e8e(28, new uzc[]{new uzc(10, 46), new uzc(23, 47)}), new e8e(30, new uzc[]{new uzc(10, 24), new uzc(35, 25)}), new e8e(30, new uzc[]{new uzc(19, 15), new uzc(35, 16)})), new vzc(33, new int[]{6, 30, 58, 86, j38.y1, j38.X1}, new e8e(30, new uzc[]{new uzc(17, j38.z1), new uzc(1, j38.A1)}), new e8e(28, new uzc[]{new uzc(14, 46), new uzc(21, 47)}), new e8e(30, new uzc[]{new uzc(29, 24), new uzc(19, 25)}), new e8e(30, new uzc[]{new uzc(11, 15), new uzc(46, 16)})), new vzc(34, new int[]{6, 34, 62, 90, j38.C1, j38.b2}, new e8e(30, new uzc[]{new uzc(13, j38.z1), new uzc(6, j38.A1)}), new e8e(28, new uzc[]{new uzc(14, 46), new uzc(23, 47)}), new e8e(30, new uzc[]{new uzc(44, 24), new uzc(7, 25)}), new e8e(30, new uzc[]{new uzc(59, 16), new uzc(1, 17)})), new vzc(35, new int[]{6, 30, 54, 78, j38.m1, j38.J1, j38.f2}, new e8e(30, new uzc[]{new uzc(12, j38.F1), new uzc(7, j38.G1)}), new e8e(28, new uzc[]{new uzc(12, 47), new uzc(26, 48)}), new e8e(30, new uzc[]{new uzc(39, 24), new uzc(14, 25)}), new e8e(30, new uzc[]{new uzc(22, 15), new uzc(41, 16)})), new vzc(36, new int[]{6, 24, 50, 76, j38.m1, 128, j38.j2}, new e8e(30, new uzc[]{new uzc(6, j38.F1), new uzc(14, j38.G1)}), new e8e(28, new uzc[]{new uzc(6, 47), new uzc(34, 48)}), new e8e(30, new uzc[]{new uzc(46, 24), new uzc(10, 25)}), new e8e(30, new uzc[]{new uzc(2, 15), new uzc(64, 16)})), new vzc(37, new int[]{6, 28, 54, 80, j38.q1, j38.P1, j38.n2}, new e8e(30, new uzc[]{new uzc(17, j38.G1), new uzc(4, 123)}), new e8e(28, new uzc[]{new uzc(29, 46), new uzc(14, 47)}), new e8e(30, new uzc[]{new uzc(49, 24), new uzc(10, 25)}), new e8e(30, new uzc[]{new uzc(24, 15), new uzc(46, 16)})), new vzc(38, new int[]{6, 32, 58, 84, j38.u1, 136, j38.r2}, new e8e(30, new uzc[]{new uzc(4, j38.G1), new uzc(18, 123)}), new e8e(28, new uzc[]{new uzc(13, 46), new uzc(32, 47)}), new e8e(30, new uzc[]{new uzc(48, 24), new uzc(14, 25)}), new e8e(30, new uzc[]{new uzc(42, 15), new uzc(32, 16)})), new vzc(39, new int[]{6, 26, 54, 82, j38.u1, j38.T1, j38.v2}, new e8e(30, new uzc[]{new uzc(20, j38.B1), new uzc(4, j38.C1)}), new e8e(28, new uzc[]{new uzc(40, 47), new uzc(7, 48)}), new e8e(30, new uzc[]{new uzc(43, 24), new uzc(22, 25)}), new e8e(30, new uzc[]{new uzc(10, 15), new uzc(67, 16)})), new vzc(40, new int[]{6, 30, 58, 86, j38.y1, j38.X1, j38.z2}, new e8e(30, new uzc[]{new uzc(19, j38.C1), new uzc(6, j38.D1)}), new e8e(28, new uzc[]{new uzc(18, 47), new uzc(31, 48)}), new e8e(30, new uzc[]{new uzc(34, 24), new uzc(34, 25)}), new e8e(30, new uzc[]{new uzc(20, 15), new uzc(61, 16)}))};
    }

    public static vzc b(int i) {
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

    public static vzc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        qf8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
