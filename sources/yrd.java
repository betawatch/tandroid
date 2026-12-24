// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class yrd {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(al0 al0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    al0Var.c(i5, i4);
                    al0Var.c(i5, i6);
                    al0Var.c(i4, i5);
                    al0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        al0Var.c(i7, i7);
        int i8 = i7 + 1;
        al0Var.c(i8, i7);
        al0Var.c(i7, i8);
        int i9 = i + i2;
        al0Var.c(i9, i7);
        al0Var.c(i9, i8);
        al0Var.c(i9, i9 - 1);
    }

    public static zk0 b(zk0 zk0Var, int i, int i2) {
        iz4 iz4Var;
        int i3 = zk0Var.b / i2;
        if (i2 == 4) {
            iz4Var = iz4.k;
        } else if (i2 == 6) {
            iz4Var = iz4.j;
        } else if (i2 == 8) {
            iz4Var = iz4.m;
        } else if (i2 == 10) {
            iz4Var = iz4.i;
        } else {
            if (i2 != 12) {
                vi6.i(nu9.k(i2, "Unsupported word size "));
                return null;
            }
            iz4Var = iz4.h;
        }
        xq4 xq4Var = new xq4(iz4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = zk0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= zk0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        xq4Var.Z(iArr, i4 - i3);
        zk0 zk0Var2 = new zk0();
        zk0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            zk0Var2.b(iArr[i9], i2);
        }
        return zk0Var2;
    }

    public static zk0 c(zk0 zk0Var, int i) {
        zk0 zk0Var2 = new zk0();
        int i2 = zk0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || zk0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                zk0Var2.b(i8, i);
            } else if (i8 == 0) {
                zk0Var2.b(i5 | 1, i);
            } else {
                zk0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return zk0Var2;
    }
}
