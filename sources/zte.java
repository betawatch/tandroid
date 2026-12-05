// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class zte {
    public static boolean a(l48 l48Var, in4 in4Var, int i, u21 u21Var) {
        long C = l48Var.C();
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
            if (i4 != in4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || in4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != in4Var.i) || z2) {
            return false;
        }
        try {
            long I = l48Var.I();
            if (!z) {
                I *= in4Var.b;
            }
            long j2 = in4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            u21Var.a = I;
            int b = b(i2, l48Var);
            long j3 = in4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < in4Var.a) || b > in4Var.b) {
                return false;
            }
            int i6 = in4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != in4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = l48Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (l48Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = l48Var.A();
            int i7 = l48Var.b;
            byte[] bArr = l48Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = l48Var.b; i10 < i8; i10++) {
                i9 = wjc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = wjc.a;
            if (A != i9) {
                return false;
            }
            if (l48Var.a() != 0) {
                int j4 = l48Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & rt7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    qnd.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, l48 l48Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return rt7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = l48Var.A();
                return A + 1;
            case 7:
                A = l48Var.H();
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
