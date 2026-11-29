// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ygd {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(rk0 rk0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    rk0Var.c(i5, i4);
                    rk0Var.c(i5, i6);
                    rk0Var.c(i4, i5);
                    rk0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        rk0Var.c(i7, i7);
        int i8 = i7 + 1;
        rk0Var.c(i8, i7);
        rk0Var.c(i7, i8);
        int i9 = i + i2;
        rk0Var.c(i9, i7);
        rk0Var.c(i9, i8);
        rk0Var.c(i9, i9 - 1);
    }

    public static qk0 b(qk0 qk0Var, int i, int i2) {
        dw4 dw4Var;
        int i3 = qk0Var.b / i2;
        if (i2 == 4) {
            dw4Var = dw4.k;
        } else if (i2 == 6) {
            dw4Var = dw4.j;
        } else if (i2 == 8) {
            dw4Var = dw4.m;
        } else if (i2 == 10) {
            dw4Var = dw4.i;
        } else {
            if (i2 != 12) {
                no5.i(mk9.k(i2, "Unsupported word size "));
                return null;
            }
            dw4Var = dw4.h;
        }
        do4 do4Var = new do4(dw4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = qk0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= qk0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        do4Var.W(iArr, i4 - i3);
        qk0 qk0Var2 = new qk0();
        qk0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            qk0Var2.b(iArr[i9], i2);
        }
        return qk0Var2;
    }

    public static qk0 c(qk0 qk0Var, int i) {
        qk0 qk0Var2 = new qk0();
        int i2 = qk0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || qk0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                qk0Var2.b(i8, i);
            } else if (i8 == 0) {
                qk0Var2.b(i5 | 1, i);
            } else {
                qk0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return qk0Var2;
    }
}
