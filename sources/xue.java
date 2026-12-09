// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class xue {
    public static boolean a(z58 z58Var, on4 on4Var, int i, e31 e31Var) {
        long C = z58Var.C();
        long j = C >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((C >> 12) & 15);
        int i3 = (int) ((C >> 8) & 15);
        int i4 = (int) ((C >> 4) & 15);
        int i5 = (int) ((C >> 1) & 7);
        boolean z2 = (C & 1) == 1;
        if (i4 <= 7) {
            if (i4 != on4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || on4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != on4Var.i) || z2) {
            return false;
        }
        try {
            long I = z58Var.I();
            if (!z) {
                I *= on4Var.b;
            }
            long j2 = on4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            e31Var.a = I;
            int b = b(i2, z58Var);
            long j3 = on4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < on4Var.a) || b > on4Var.b) {
                return false;
            }
            int i6 = on4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != on4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = z58Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (z58Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = z58Var.A();
            int i7 = z58Var.b;
            byte[] bArr = z58Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = z58Var.b; i10 < i8; i10++) {
                i9 = wkc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = wkc.a;
            if (A != i9) {
                return false;
            }
            if (z58Var.a() != 0) {
                int j4 = z58Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & dv7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    ood.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, z58 z58Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return dv7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = z58Var.A();
                return A + 1;
            case 7:
                A = z58Var.H();
                return A + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = i - 8;
                i3 = 256;
                return i3 << i2;
            default:
                return -1;
        }
    }
}
