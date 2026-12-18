// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class zyd {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(ml0 ml0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    ml0Var.c(i5, i4);
                    ml0Var.c(i5, i6);
                    ml0Var.c(i4, i5);
                    ml0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        ml0Var.c(i7, i7);
        int i8 = i7 + 1;
        ml0Var.c(i8, i7);
        ml0Var.c(i7, i8);
        int i9 = i + i2;
        ml0Var.c(i9, i7);
        ml0Var.c(i9, i8);
        ml0Var.c(i9, i9 - 1);
    }

    public static ll0 b(ll0 ll0Var, int i, int i2) {
        f35 f35Var;
        int i3 = ll0Var.b / i2;
        if (i2 == 4) {
            f35Var = f35.k;
        } else if (i2 == 6) {
            f35Var = f35.j;
        } else if (i2 == 8) {
            f35Var = f35.m;
        } else if (i2 == 10) {
            f35Var = f35.i;
        } else {
            if (i2 != 12) {
                nn6.k(le9.l(i2, "Unsupported word size "));
                return null;
            }
            f35Var = f35.h;
        }
        bb4 bb4Var = new bb4(f35Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = ll0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= ll0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        bb4Var.f(iArr, i4 - i3);
        ll0 ll0Var2 = new ll0();
        ll0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            ll0Var2.b(iArr[i9], i2);
        }
        return ll0Var2;
    }

    public static ll0 c(ll0 ll0Var, int i) {
        ll0 ll0Var2 = new ll0();
        int i2 = ll0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || ll0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                ll0Var2.b(i8, i);
            } else if (i8 == 0) {
                ll0Var2.b(i5 | 1, i);
            } else {
                ll0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return ll0Var2;
    }
}
