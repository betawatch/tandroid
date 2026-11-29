// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zgc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final zgc[] f = a();
    public final byte a;
    public final int[] b;
    public final nnd[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public zgc(int i, int[] iArr, nnd... nndVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = nndVarArr;
        nnd nndVar = nndVarArr[0];
        byte b = nndVar.a;
        int i2 = 0;
        for (ygc ygcVar : (ygc[]) nndVar.b) {
            i2 += (ygcVar.b + b) * ygcVar.a;
        }
        this.d = i2;
    }

    public static zgc[] a() {
        int i = 10;
        zgc zgcVar = new zgc(1, new int[0], new nnd(7, new ygc[]{new ygc(1, 19)}), new nnd(i, new ygc[]{new ygc(1, 16)}), new nnd(13, new ygc[]{new ygc(1, 13)}), new nnd(17, new ygc[]{new ygc(1, 9)}));
        int i2 = 22;
        zgc zgcVar2 = new zgc(2, new int[]{6, 18}, new nnd(i, new ygc[]{new ygc(1, 34)}), new nnd(16, new ygc[]{new ygc(1, 28)}), new nnd(i2, new ygc[]{new ygc(1, 22)}), new nnd(28, new ygc[]{new ygc(1, 16)}));
        int i3 = 26;
        zgc zgcVar3 = new zgc(3, new int[]{6, 22}, new nnd(15, new ygc[]{new ygc(1, 55)}), new nnd(i3, new ygc[]{new ygc(1, 44)}), new nnd(18, new ygc[]{new ygc(2, 17)}), new nnd(i2, new ygc[]{new ygc(2, 13)}));
        zgc zgcVar4 = new zgc(4, new int[]{6, 26}, new nnd(20, new ygc[]{new ygc(1, 80)}), new nnd(18, new ygc[]{new ygc(2, 32)}), new nnd(i3, new ygc[]{new ygc(2, 24)}), new nnd(16, new ygc[]{new ygc(4, 9)}));
        zgc zgcVar5 = new zgc(5, new int[]{6, 30}, new nnd(i3, new ygc[]{new ygc(1, op7.s1)}), new nnd(24, new ygc[]{new ygc(2, 43)}), new nnd(18, new ygc[]{new ygc(2, 15), new ygc(2, 16)}), new nnd(22, new ygc[]{new ygc(2, 11), new ygc(2, 12)}));
        zgc zgcVar6 = new zgc(6, new int[]{6, 34}, new nnd(18, new ygc[]{new ygc(2, 68)}), new nnd(16, new ygc[]{new ygc(4, 27)}), new nnd(24, new ygc[]{new ygc(4, 19)}), new nnd(28, new ygc[]{new ygc(4, 15)}));
        zgc zgcVar7 = new zgc(7, new int[]{6, 22, 38}, new nnd(20, new ygc[]{new ygc(2, 78)}), new nnd(18, new ygc[]{new ygc(4, 31)}), new nnd(18, new ygc[]{new ygc(2, 14), new ygc(4, 15)}), new nnd(26, new ygc[]{new ygc(4, 13), new ygc(1, 14)}));
        int i4 = 22;
        zgc zgcVar8 = new zgc(8, new int[]{6, 24, 42}, new nnd(24, new ygc[]{new ygc(2, 97)}), new nnd(i4, new ygc[]{new ygc(2, 38), new ygc(2, 39)}), new nnd(i4, new ygc[]{new ygc(4, 18), new ygc(2, 19)}), new nnd(26, new ygc[]{new ygc(4, 14), new ygc(2, 15)}));
        zgc zgcVar9 = new zgc(9, new int[]{6, 26, 46}, new nnd(30, new ygc[]{new ygc(2, op7.A1)}), new nnd(22, new ygc[]{new ygc(3, 36), new ygc(2, 37)}), new nnd(20, new ygc[]{new ygc(4, 16), new ygc(4, 17)}), new nnd(24, new ygc[]{new ygc(4, 12), new ygc(4, 13)}));
        zgc zgcVar10 = new zgc(10, new int[]{6, 28, 50}, new nnd(18, new ygc[]{new ygc(2, 68), new ygc(2, 69)}), new nnd(26, new ygc[]{new ygc(4, 43), new ygc(1, 44)}), new nnd(24, new ygc[]{new ygc(6, 19), new ygc(2, 20)}), new nnd(28, new ygc[]{new ygc(6, 15), new ygc(2, 16)}));
        zgc zgcVar11 = new zgc(11, new int[]{6, 30, 54}, new nnd(20, new ygc[]{new ygc(4, 81)}), new nnd(30, new ygc[]{new ygc(1, 50), new ygc(4, 51)}), new nnd(28, new ygc[]{new ygc(4, 22), new ygc(4, 23)}), new nnd(24, new ygc[]{new ygc(3, 12), new ygc(8, 13)}));
        zgc zgcVar12 = new zgc(12, new int[]{6, 32, 58}, new nnd(24, new ygc[]{new ygc(2, 92), new ygc(2, 93)}), new nnd(22, new ygc[]{new ygc(6, 36), new ygc(2, 37)}), new nnd(26, new ygc[]{new ygc(4, 20), new ygc(6, 21)}), new nnd(28, new ygc[]{new ygc(7, 14), new ygc(4, 15)}));
        zgc zgcVar13 = new zgc(13, new int[]{6, 34, 62}, new nnd(26, new ygc[]{new ygc(4, op7.r1)}), new nnd(22, new ygc[]{new ygc(8, 37), new ygc(1, 38)}), new nnd(24, new ygc[]{new ygc(8, 20), new ygc(4, 21)}), new nnd(22, new ygc[]{new ygc(12, 11), new ygc(4, 12)}));
        zgc zgcVar14 = new zgc(14, new int[]{6, 26, 46, 66}, new nnd(30, new ygc[]{new ygc(3, op7.z1), new ygc(1, op7.A1)}), new nnd(24, new ygc[]{new ygc(4, 40), new ygc(5, 41)}), new nnd(20, new ygc[]{new ygc(11, 16), new ygc(5, 17)}), new nnd(24, new ygc[]{new ygc(11, 12), new ygc(5, 13)}));
        zgc zgcVar15 = new zgc(15, new int[]{6, 26, 48, 70}, new nnd(22, new ygc[]{new ygc(5, 87), new ygc(1, 88)}), new nnd(24, new ygc[]{new ygc(5, 41), new ygc(5, 42)}), new nnd(30, new ygc[]{new ygc(5, 24), new ygc(7, 25)}), new nnd(24, new ygc[]{new ygc(11, 12), new ygc(7, 13)}));
        zgc zgcVar16 = new zgc(16, new int[]{6, 26, 50, 74}, new nnd(24, new ygc[]{new ygc(5, 98), new ygc(1, 99)}), new nnd(28, new ygc[]{new ygc(7, 45), new ygc(3, 46)}), new nnd(24, new ygc[]{new ygc(15, 19), new ygc(2, 20)}), new nnd(30, new ygc[]{new ygc(3, 15), new ygc(13, 16)}));
        zgc zgcVar17 = new zgc(17, new int[]{6, 30, 54, 78}, new nnd(28, new ygc[]{new ygc(1, op7.r1), new ygc(5, op7.s1)}), new nnd(28, new ygc[]{new ygc(10, 46), new ygc(1, 47)}), new nnd(28, new ygc[]{new ygc(1, 22), new ygc(15, 23)}), new nnd(28, new ygc[]{new ygc(2, 14), new ygc(17, 15)}));
        zgc zgcVar18 = new zgc(18, new int[]{6, 30, 56, 82}, new nnd(30, new ygc[]{new ygc(5, op7.E1), new ygc(1, 121)}), new nnd(26, new ygc[]{new ygc(9, 43), new ygc(4, 44)}), new nnd(28, new ygc[]{new ygc(17, 22), new ygc(1, 23)}), new nnd(28, new ygc[]{new ygc(2, 14), new ygc(19, 15)}));
        zgc zgcVar19 = new zgc(19, new int[]{6, 30, 58, 86}, new nnd(28, new ygc[]{new ygc(3, op7.x1), new ygc(4, op7.y1)}), new nnd(26, new ygc[]{new ygc(3, 44), new ygc(11, 45)}), new nnd(26, new ygc[]{new ygc(17, 21), new ygc(4, 22)}), new nnd(26, new ygc[]{new ygc(9, 13), new ygc(16, 14)}));
        int i5 = 28;
        zgc zgcVar20 = new zgc(20, new int[]{6, 34, 62, 90}, new nnd(28, new ygc[]{new ygc(3, op7.r1), new ygc(5, op7.s1)}), new nnd(26, new ygc[]{new ygc(3, 41), new ygc(13, 42)}), new nnd(30, new ygc[]{new ygc(15, 24), new ygc(5, 25)}), new nnd(i5, new ygc[]{new ygc(15, 15), new ygc(10, 16)}));
        zgc zgcVar21 = new zgc(21, new int[]{6, 28, 50, 72, 94}, new nnd(i5, new ygc[]{new ygc(4, op7.A1), new ygc(4, op7.B1)}), new nnd(26, new ygc[]{new ygc(17, 42)}), new nnd(28, new ygc[]{new ygc(17, 22), new ygc(6, 23)}), new nnd(30, new ygc[]{new ygc(19, 16), new ygc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new zgc[]{zgcVar, zgcVar2, zgcVar3, zgcVar4, zgcVar5, zgcVar6, zgcVar7, zgcVar8, zgcVar9, zgcVar10, zgcVar11, zgcVar12, zgcVar13, zgcVar14, zgcVar15, zgcVar16, zgcVar17, zgcVar18, zgcVar19, zgcVar20, zgcVar21, new zgc(22, new int[]{6, 26, 50, 74, 98}, new nnd(i6, new ygc[]{new ygc(2, op7.v1), new ygc(7, op7.w1)}), new nnd(i6, new ygc[]{new ygc(17, 46)}), new nnd(30, new ygc[]{new ygc(7, 24), new ygc(16, 25)}), new nnd(24, new ygc[]{new ygc(34, 13)})), new zgc(23, new int[]{6, 30, 54, 78, op7.m1}, new nnd(30, new ygc[]{new ygc(4, 121), new ygc(5, op7.F1)}), new nnd(28, new ygc[]{new ygc(4, 47), new ygc(14, 48)}), new nnd(30, new ygc[]{new ygc(11, 24), new ygc(14, 25)}), new nnd(30, new ygc[]{new ygc(16, 15), new ygc(14, 16)})), new zgc(24, new int[]{6, 28, 54, 80, op7.q1}, new nnd(30, new ygc[]{new ygc(6, op7.B1), new ygc(4, op7.C1)}), new nnd(28, new ygc[]{new ygc(6, 45), new ygc(14, 46)}), new nnd(30, new ygc[]{new ygc(11, 24), new ygc(16, 25)}), new nnd(30, new ygc[]{new ygc(30, 16), new ygc(2, 17)})), new zgc(25, new int[]{6, 32, 58, 84, op7.u1}, new nnd(26, new ygc[]{new ygc(8, op7.q1), new ygc(4, op7.r1)}), new nnd(28, new ygc[]{new ygc(8, 47), new ygc(13, 48)}), new nnd(30, new ygc[]{new ygc(7, 24), new ygc(22, 25)}), new nnd(30, new ygc[]{new ygc(22, 15), new ygc(13, 16)})), new zgc(26, new int[]{6, 30, 58, 86, op7.y1}, new nnd(i7, new ygc[]{new ygc(10, op7.y1), new ygc(2, op7.z1)}), new nnd(i7, new ygc[]{new ygc(19, 46), new ygc(4, 47)}), new nnd(28, new ygc[]{new ygc(28, 22), new ygc(6, 23)}), new nnd(30, new ygc[]{new ygc(33, 16), new ygc(4, 17)})), new zgc(27, new int[]{6, 34, 62, 90, op7.C1}, new nnd(30, new ygc[]{new ygc(8, op7.F1), new ygc(4, op7.G1)}), new nnd(28, new ygc[]{new ygc(22, 45), new ygc(3, 46)}), new nnd(30, new ygc[]{new ygc(8, 23), new ygc(26, 24)}), new nnd(30, new ygc[]{new ygc(12, 15), new ygc(28, 16)})), new zgc(28, new int[]{6, 26, 50, 74, 98, op7.F1}, new nnd(30, new ygc[]{new ygc(3, op7.B1), new ygc(10, op7.C1)}), new nnd(28, new ygc[]{new ygc(3, 45), new ygc(23, 46)}), new nnd(30, new ygc[]{new ygc(4, 24), new ygc(31, 25)}), new nnd(30, new ygc[]{new ygc(11, 15), new ygc(31, 16)})), new zgc(29, new int[]{6, 30, 54, 78, op7.m1, op7.J1}, new nnd(30, new ygc[]{new ygc(7, op7.A1), new ygc(7, op7.B1)}), new nnd(28, new ygc[]{new ygc(21, 45), new ygc(7, 46)}), new nnd(30, new ygc[]{new ygc(1, 23), new ygc(37, 24)}), new nnd(30, new ygc[]{new ygc(19, 15), new ygc(26, 16)})), new zgc(30, new int[]{6, 26, 52, 78, op7.o1, op7.N1}, new nnd(30, new ygc[]{new ygc(5, op7.z1), new ygc(10, op7.A1)}), new nnd(28, new ygc[]{new ygc(19, 47), new ygc(10, 48)}), new nnd(30, new ygc[]{new ygc(15, 24), new ygc(25, 25)}), new nnd(30, new ygc[]{new ygc(23, 15), new ygc(25, 16)})), new zgc(31, new int[]{6, 30, 56, 82, op7.s1, 134}, new nnd(30, new ygc[]{new ygc(13, op7.z1), new ygc(3, op7.A1)}), new nnd(28, new ygc[]{new ygc(2, 46), new ygc(29, 47)}), new nnd(30, new ygc[]{new ygc(42, 24), new ygc(1, 25)}), new nnd(30, new ygc[]{new ygc(23, 15), new ygc(28, 16)})), new zgc(32, new int[]{6, 34, 60, 86, op7.w1, op7.T1}, new nnd(30, new ygc[]{new ygc(17, op7.z1)}), new nnd(28, new ygc[]{new ygc(10, 46), new ygc(23, 47)}), new nnd(30, new ygc[]{new ygc(10, 24), new ygc(35, 25)}), new nnd(30, new ygc[]{new ygc(19, 15), new ygc(35, 16)})), new zgc(33, new int[]{6, 30, 58, 86, op7.y1, op7.X1}, new nnd(30, new ygc[]{new ygc(17, op7.z1), new ygc(1, op7.A1)}), new nnd(28, new ygc[]{new ygc(14, 46), new ygc(21, 47)}), new nnd(30, new ygc[]{new ygc(29, 24), new ygc(19, 25)}), new nnd(30, new ygc[]{new ygc(11, 15), new ygc(46, 16)})), new zgc(34, new int[]{6, 34, 62, 90, op7.C1, op7.b2}, new nnd(30, new ygc[]{new ygc(13, op7.z1), new ygc(6, op7.A1)}), new nnd(28, new ygc[]{new ygc(14, 46), new ygc(23, 47)}), new nnd(30, new ygc[]{new ygc(44, 24), new ygc(7, 25)}), new nnd(30, new ygc[]{new ygc(59, 16), new ygc(1, 17)})), new zgc(35, new int[]{6, 30, 54, 78, op7.m1, op7.J1, op7.f2}, new nnd(30, new ygc[]{new ygc(12, 121), new ygc(7, op7.F1)}), new nnd(28, new ygc[]{new ygc(12, 47), new ygc(26, 48)}), new nnd(30, new ygc[]{new ygc(39, 24), new ygc(14, 25)}), new nnd(30, new ygc[]{new ygc(22, 15), new ygc(41, 16)})), new zgc(36, new int[]{6, 24, 50, 76, op7.m1, 128, op7.j2}, new nnd(30, new ygc[]{new ygc(6, 121), new ygc(14, op7.F1)}), new nnd(28, new ygc[]{new ygc(6, 47), new ygc(34, 48)}), new nnd(30, new ygc[]{new ygc(46, 24), new ygc(10, 25)}), new nnd(30, new ygc[]{new ygc(2, 15), new ygc(64, 16)})), new zgc(37, new int[]{6, 28, 54, 80, op7.q1, op7.P1, op7.n2}, new nnd(30, new ygc[]{new ygc(17, op7.F1), new ygc(4, op7.G1)}), new nnd(28, new ygc[]{new ygc(29, 46), new ygc(14, 47)}), new nnd(30, new ygc[]{new ygc(49, 24), new ygc(10, 25)}), new nnd(30, new ygc[]{new ygc(24, 15), new ygc(46, 16)})), new zgc(38, new int[]{6, 32, 58, 84, op7.u1, op7.R1, op7.r2}, new nnd(30, new ygc[]{new ygc(4, op7.F1), new ygc(18, op7.G1)}), new nnd(28, new ygc[]{new ygc(13, 46), new ygc(32, 47)}), new nnd(30, new ygc[]{new ygc(48, 24), new ygc(14, 25)}), new nnd(30, new ygc[]{new ygc(42, 15), new ygc(32, 16)})), new zgc(39, new int[]{6, 26, 54, 82, op7.u1, op7.T1, op7.v2}, new nnd(30, new ygc[]{new ygc(20, op7.B1), new ygc(4, op7.C1)}), new nnd(28, new ygc[]{new ygc(40, 47), new ygc(7, 48)}), new nnd(30, new ygc[]{new ygc(43, 24), new ygc(22, 25)}), new nnd(30, new ygc[]{new ygc(10, 15), new ygc(67, 16)})), new zgc(40, new int[]{6, 30, 58, 86, op7.y1, op7.X1, op7.z2}, new nnd(30, new ygc[]{new ygc(19, op7.C1), new ygc(6, op7.D1)}), new nnd(28, new ygc[]{new ygc(18, 47), new ygc(31, 48)}), new nnd(30, new ygc[]{new ygc(34, 24), new ygc(34, 25)}), new nnd(30, new ygc[]{new ygc(20, 15), new ygc(61, 16)}))};
    }

    public static zgc b(int i) {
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

    public static zgc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        vr8.c();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
