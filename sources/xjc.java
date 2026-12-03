// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xjc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final xjc[] f = a();
    public final byte a;
    public final int[] b;
    public final cj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public xjc(int i, int[] iArr, cj0... cj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = cj0VarArr;
        cj0 cj0Var = cj0VarArr[0];
        byte b = cj0Var.a;
        int i2 = 0;
        for (wjc wjcVar : (wjc[]) cj0Var.b) {
            i2 += (wjcVar.b + b) * wjcVar.a;
        }
        this.d = i2;
    }

    public static xjc[] a() {
        int i = 10;
        xjc xjcVar = new xjc(1, new int[0], new cj0(7, new wjc[]{new wjc(1, 19)}), new cj0(i, new wjc[]{new wjc(1, 16)}), new cj0(13, new wjc[]{new wjc(1, 13)}), new cj0(17, new wjc[]{new wjc(1, 9)}));
        int i2 = 22;
        xjc xjcVar2 = new xjc(2, new int[]{6, 18}, new cj0(i, new wjc[]{new wjc(1, 34)}), new cj0(16, new wjc[]{new wjc(1, 28)}), new cj0(i2, new wjc[]{new wjc(1, 22)}), new cj0(28, new wjc[]{new wjc(1, 16)}));
        int i3 = 26;
        xjc xjcVar3 = new xjc(3, new int[]{6, 22}, new cj0(15, new wjc[]{new wjc(1, 55)}), new cj0(i3, new wjc[]{new wjc(1, 44)}), new cj0(18, new wjc[]{new wjc(2, 17)}), new cj0(i2, new wjc[]{new wjc(2, 13)}));
        xjc xjcVar4 = new xjc(4, new int[]{6, 26}, new cj0(20, new wjc[]{new wjc(1, 80)}), new cj0(18, new wjc[]{new wjc(2, 32)}), new cj0(i3, new wjc[]{new wjc(2, 24)}), new cj0(16, new wjc[]{new wjc(4, 9)}));
        xjc xjcVar5 = new xjc(5, new int[]{6, 30}, new cj0(i3, new wjc[]{new wjc(1, ds7.s1)}), new cj0(24, new wjc[]{new wjc(2, 43)}), new cj0(18, new wjc[]{new wjc(2, 15), new wjc(2, 16)}), new cj0(22, new wjc[]{new wjc(2, 11), new wjc(2, 12)}));
        xjc xjcVar6 = new xjc(6, new int[]{6, 34}, new cj0(18, new wjc[]{new wjc(2, 68)}), new cj0(16, new wjc[]{new wjc(4, 27)}), new cj0(24, new wjc[]{new wjc(4, 19)}), new cj0(28, new wjc[]{new wjc(4, 15)}));
        xjc xjcVar7 = new xjc(7, new int[]{6, 22, 38}, new cj0(20, new wjc[]{new wjc(2, 78)}), new cj0(18, new wjc[]{new wjc(4, 31)}), new cj0(18, new wjc[]{new wjc(2, 14), new wjc(4, 15)}), new cj0(26, new wjc[]{new wjc(4, 13), new wjc(1, 14)}));
        int i4 = 22;
        xjc xjcVar8 = new xjc(8, new int[]{6, 24, 42}, new cj0(24, new wjc[]{new wjc(2, 97)}), new cj0(i4, new wjc[]{new wjc(2, 38), new wjc(2, 39)}), new cj0(i4, new wjc[]{new wjc(4, 18), new wjc(2, 19)}), new cj0(26, new wjc[]{new wjc(4, 14), new wjc(2, 15)}));
        xjc xjcVar9 = new xjc(9, new int[]{6, 26, 46}, new cj0(30, new wjc[]{new wjc(2, ds7.A1)}), new cj0(22, new wjc[]{new wjc(3, 36), new wjc(2, 37)}), new cj0(20, new wjc[]{new wjc(4, 16), new wjc(4, 17)}), new cj0(24, new wjc[]{new wjc(4, 12), new wjc(4, 13)}));
        xjc xjcVar10 = new xjc(10, new int[]{6, 28, 50}, new cj0(18, new wjc[]{new wjc(2, 68), new wjc(2, 69)}), new cj0(26, new wjc[]{new wjc(4, 43), new wjc(1, 44)}), new cj0(24, new wjc[]{new wjc(6, 19), new wjc(2, 20)}), new cj0(28, new wjc[]{new wjc(6, 15), new wjc(2, 16)}));
        xjc xjcVar11 = new xjc(11, new int[]{6, 30, 54}, new cj0(20, new wjc[]{new wjc(4, 81)}), new cj0(30, new wjc[]{new wjc(1, 50), new wjc(4, 51)}), new cj0(28, new wjc[]{new wjc(4, 22), new wjc(4, 23)}), new cj0(24, new wjc[]{new wjc(3, 12), new wjc(8, 13)}));
        xjc xjcVar12 = new xjc(12, new int[]{6, 32, 58}, new cj0(24, new wjc[]{new wjc(2, 92), new wjc(2, 93)}), new cj0(22, new wjc[]{new wjc(6, 36), new wjc(2, 37)}), new cj0(26, new wjc[]{new wjc(4, 20), new wjc(6, 21)}), new cj0(28, new wjc[]{new wjc(7, 14), new wjc(4, 15)}));
        xjc xjcVar13 = new xjc(13, new int[]{6, 34, 62}, new cj0(26, new wjc[]{new wjc(4, ds7.r1)}), new cj0(22, new wjc[]{new wjc(8, 37), new wjc(1, 38)}), new cj0(24, new wjc[]{new wjc(8, 20), new wjc(4, 21)}), new cj0(22, new wjc[]{new wjc(12, 11), new wjc(4, 12)}));
        xjc xjcVar14 = new xjc(14, new int[]{6, 26, 46, 66}, new cj0(30, new wjc[]{new wjc(3, ds7.z1), new wjc(1, ds7.A1)}), new cj0(24, new wjc[]{new wjc(4, 40), new wjc(5, 41)}), new cj0(20, new wjc[]{new wjc(11, 16), new wjc(5, 17)}), new cj0(24, new wjc[]{new wjc(11, 12), new wjc(5, 13)}));
        xjc xjcVar15 = new xjc(15, new int[]{6, 26, 48, 70}, new cj0(22, new wjc[]{new wjc(5, 87), new wjc(1, 88)}), new cj0(24, new wjc[]{new wjc(5, 41), new wjc(5, 42)}), new cj0(30, new wjc[]{new wjc(5, 24), new wjc(7, 25)}), new cj0(24, new wjc[]{new wjc(11, 12), new wjc(7, 13)}));
        xjc xjcVar16 = new xjc(16, new int[]{6, 26, 50, 74}, new cj0(24, new wjc[]{new wjc(5, 98), new wjc(1, 99)}), new cj0(28, new wjc[]{new wjc(7, 45), new wjc(3, 46)}), new cj0(24, new wjc[]{new wjc(15, 19), new wjc(2, 20)}), new cj0(30, new wjc[]{new wjc(3, 15), new wjc(13, 16)}));
        xjc xjcVar17 = new xjc(17, new int[]{6, 30, 54, 78}, new cj0(28, new wjc[]{new wjc(1, ds7.r1), new wjc(5, ds7.s1)}), new cj0(28, new wjc[]{new wjc(10, 46), new wjc(1, 47)}), new cj0(28, new wjc[]{new wjc(1, 22), new wjc(15, 23)}), new cj0(28, new wjc[]{new wjc(2, 14), new wjc(17, 15)}));
        xjc xjcVar18 = new xjc(18, new int[]{6, 30, 56, 82}, new cj0(30, new wjc[]{new wjc(5, ds7.E1), new wjc(1, 121)}), new cj0(26, new wjc[]{new wjc(9, 43), new wjc(4, 44)}), new cj0(28, new wjc[]{new wjc(17, 22), new wjc(1, 23)}), new cj0(28, new wjc[]{new wjc(2, 14), new wjc(19, 15)}));
        xjc xjcVar19 = new xjc(19, new int[]{6, 30, 58, 86}, new cj0(28, new wjc[]{new wjc(3, ds7.x1), new wjc(4, ds7.y1)}), new cj0(26, new wjc[]{new wjc(3, 44), new wjc(11, 45)}), new cj0(26, new wjc[]{new wjc(17, 21), new wjc(4, 22)}), new cj0(26, new wjc[]{new wjc(9, 13), new wjc(16, 14)}));
        int i5 = 28;
        xjc xjcVar20 = new xjc(20, new int[]{6, 34, 62, 90}, new cj0(28, new wjc[]{new wjc(3, ds7.r1), new wjc(5, ds7.s1)}), new cj0(26, new wjc[]{new wjc(3, 41), new wjc(13, 42)}), new cj0(30, new wjc[]{new wjc(15, 24), new wjc(5, 25)}), new cj0(i5, new wjc[]{new wjc(15, 15), new wjc(10, 16)}));
        xjc xjcVar21 = new xjc(21, new int[]{6, 28, 50, 72, 94}, new cj0(i5, new wjc[]{new wjc(4, ds7.A1), new wjc(4, ds7.B1)}), new cj0(26, new wjc[]{new wjc(17, 42)}), new cj0(28, new wjc[]{new wjc(17, 22), new wjc(6, 23)}), new cj0(30, new wjc[]{new wjc(19, 16), new wjc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new xjc[]{xjcVar, xjcVar2, xjcVar3, xjcVar4, xjcVar5, xjcVar6, xjcVar7, xjcVar8, xjcVar9, xjcVar10, xjcVar11, xjcVar12, xjcVar13, xjcVar14, xjcVar15, xjcVar16, xjcVar17, xjcVar18, xjcVar19, xjcVar20, xjcVar21, new xjc(22, new int[]{6, 26, 50, 74, 98}, new cj0(i6, new wjc[]{new wjc(2, ds7.v1), new wjc(7, ds7.w1)}), new cj0(i6, new wjc[]{new wjc(17, 46)}), new cj0(30, new wjc[]{new wjc(7, 24), new wjc(16, 25)}), new cj0(24, new wjc[]{new wjc(34, 13)})), new xjc(23, new int[]{6, 30, 54, 78, ds7.m1}, new cj0(30, new wjc[]{new wjc(4, 121), new wjc(5, ds7.F1)}), new cj0(28, new wjc[]{new wjc(4, 47), new wjc(14, 48)}), new cj0(30, new wjc[]{new wjc(11, 24), new wjc(14, 25)}), new cj0(30, new wjc[]{new wjc(16, 15), new wjc(14, 16)})), new xjc(24, new int[]{6, 28, 54, 80, ds7.q1}, new cj0(30, new wjc[]{new wjc(6, ds7.B1), new wjc(4, ds7.C1)}), new cj0(28, new wjc[]{new wjc(6, 45), new wjc(14, 46)}), new cj0(30, new wjc[]{new wjc(11, 24), new wjc(16, 25)}), new cj0(30, new wjc[]{new wjc(30, 16), new wjc(2, 17)})), new xjc(25, new int[]{6, 32, 58, 84, ds7.u1}, new cj0(26, new wjc[]{new wjc(8, ds7.q1), new wjc(4, ds7.r1)}), new cj0(28, new wjc[]{new wjc(8, 47), new wjc(13, 48)}), new cj0(30, new wjc[]{new wjc(7, 24), new wjc(22, 25)}), new cj0(30, new wjc[]{new wjc(22, 15), new wjc(13, 16)})), new xjc(26, new int[]{6, 30, 58, 86, ds7.y1}, new cj0(i7, new wjc[]{new wjc(10, ds7.y1), new wjc(2, ds7.z1)}), new cj0(i7, new wjc[]{new wjc(19, 46), new wjc(4, 47)}), new cj0(28, new wjc[]{new wjc(28, 22), new wjc(6, 23)}), new cj0(30, new wjc[]{new wjc(33, 16), new wjc(4, 17)})), new xjc(27, new int[]{6, 34, 62, 90, ds7.C1}, new cj0(30, new wjc[]{new wjc(8, ds7.F1), new wjc(4, ds7.G1)}), new cj0(28, new wjc[]{new wjc(22, 45), new wjc(3, 46)}), new cj0(30, new wjc[]{new wjc(8, 23), new wjc(26, 24)}), new cj0(30, new wjc[]{new wjc(12, 15), new wjc(28, 16)})), new xjc(28, new int[]{6, 26, 50, 74, 98, ds7.F1}, new cj0(30, new wjc[]{new wjc(3, ds7.B1), new wjc(10, ds7.C1)}), new cj0(28, new wjc[]{new wjc(3, 45), new wjc(23, 46)}), new cj0(30, new wjc[]{new wjc(4, 24), new wjc(31, 25)}), new cj0(30, new wjc[]{new wjc(11, 15), new wjc(31, 16)})), new xjc(29, new int[]{6, 30, 54, 78, ds7.m1, ds7.J1}, new cj0(30, new wjc[]{new wjc(7, ds7.A1), new wjc(7, ds7.B1)}), new cj0(28, new wjc[]{new wjc(21, 45), new wjc(7, 46)}), new cj0(30, new wjc[]{new wjc(1, 23), new wjc(37, 24)}), new cj0(30, new wjc[]{new wjc(19, 15), new wjc(26, 16)})), new xjc(30, new int[]{6, 26, 52, 78, ds7.o1, ds7.N1}, new cj0(30, new wjc[]{new wjc(5, ds7.z1), new wjc(10, ds7.A1)}), new cj0(28, new wjc[]{new wjc(19, 47), new wjc(10, 48)}), new cj0(30, new wjc[]{new wjc(15, 24), new wjc(25, 25)}), new cj0(30, new wjc[]{new wjc(23, 15), new wjc(25, 16)})), new xjc(31, new int[]{6, 30, 56, 82, ds7.s1, 134}, new cj0(30, new wjc[]{new wjc(13, ds7.z1), new wjc(3, ds7.A1)}), new cj0(28, new wjc[]{new wjc(2, 46), new wjc(29, 47)}), new cj0(30, new wjc[]{new wjc(42, 24), new wjc(1, 25)}), new cj0(30, new wjc[]{new wjc(23, 15), new wjc(28, 16)})), new xjc(32, new int[]{6, 34, 60, 86, ds7.w1, ds7.T1}, new cj0(30, new wjc[]{new wjc(17, ds7.z1)}), new cj0(28, new wjc[]{new wjc(10, 46), new wjc(23, 47)}), new cj0(30, new wjc[]{new wjc(10, 24), new wjc(35, 25)}), new cj0(30, new wjc[]{new wjc(19, 15), new wjc(35, 16)})), new xjc(33, new int[]{6, 30, 58, 86, ds7.y1, ds7.X1}, new cj0(30, new wjc[]{new wjc(17, ds7.z1), new wjc(1, ds7.A1)}), new cj0(28, new wjc[]{new wjc(14, 46), new wjc(21, 47)}), new cj0(30, new wjc[]{new wjc(29, 24), new wjc(19, 25)}), new cj0(30, new wjc[]{new wjc(11, 15), new wjc(46, 16)})), new xjc(34, new int[]{6, 34, 62, 90, ds7.C1, ds7.b2}, new cj0(30, new wjc[]{new wjc(13, ds7.z1), new wjc(6, ds7.A1)}), new cj0(28, new wjc[]{new wjc(14, 46), new wjc(23, 47)}), new cj0(30, new wjc[]{new wjc(44, 24), new wjc(7, 25)}), new cj0(30, new wjc[]{new wjc(59, 16), new wjc(1, 17)})), new xjc(35, new int[]{6, 30, 54, 78, ds7.m1, ds7.J1, ds7.f2}, new cj0(30, new wjc[]{new wjc(12, 121), new wjc(7, ds7.F1)}), new cj0(28, new wjc[]{new wjc(12, 47), new wjc(26, 48)}), new cj0(30, new wjc[]{new wjc(39, 24), new wjc(14, 25)}), new cj0(30, new wjc[]{new wjc(22, 15), new wjc(41, 16)})), new xjc(36, new int[]{6, 24, 50, 76, ds7.m1, 128, ds7.j2}, new cj0(30, new wjc[]{new wjc(6, 121), new wjc(14, ds7.F1)}), new cj0(28, new wjc[]{new wjc(6, 47), new wjc(34, 48)}), new cj0(30, new wjc[]{new wjc(46, 24), new wjc(10, 25)}), new cj0(30, new wjc[]{new wjc(2, 15), new wjc(64, 16)})), new xjc(37, new int[]{6, 28, 54, 80, ds7.q1, ds7.P1, ds7.n2}, new cj0(30, new wjc[]{new wjc(17, ds7.F1), new wjc(4, ds7.G1)}), new cj0(28, new wjc[]{new wjc(29, 46), new wjc(14, 47)}), new cj0(30, new wjc[]{new wjc(49, 24), new wjc(10, 25)}), new cj0(30, new wjc[]{new wjc(24, 15), new wjc(46, 16)})), new xjc(38, new int[]{6, 32, 58, 84, ds7.u1, ds7.R1, ds7.r2}, new cj0(30, new wjc[]{new wjc(4, ds7.F1), new wjc(18, ds7.G1)}), new cj0(28, new wjc[]{new wjc(13, 46), new wjc(32, 47)}), new cj0(30, new wjc[]{new wjc(48, 24), new wjc(14, 25)}), new cj0(30, new wjc[]{new wjc(42, 15), new wjc(32, 16)})), new xjc(39, new int[]{6, 26, 54, 82, ds7.u1, ds7.T1, ds7.v2}, new cj0(30, new wjc[]{new wjc(20, ds7.B1), new wjc(4, ds7.C1)}), new cj0(28, new wjc[]{new wjc(40, 47), new wjc(7, 48)}), new cj0(30, new wjc[]{new wjc(43, 24), new wjc(22, 25)}), new cj0(30, new wjc[]{new wjc(10, 15), new wjc(67, 16)})), new xjc(40, new int[]{6, 30, 58, 86, ds7.y1, ds7.X1, ds7.z2}, new cj0(30, new wjc[]{new wjc(19, ds7.C1), new wjc(6, ds7.D1)}), new cj0(28, new wjc[]{new wjc(18, 47), new wjc(31, 48)}), new cj0(30, new wjc[]{new wjc(34, 24), new wjc(34, 25)}), new cj0(30, new wjc[]{new wjc(20, 15), new wjc(61, 16)}))};
    }

    public static xjc b(int i) {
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

    public static xjc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        yf8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
