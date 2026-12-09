// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class vnd {
    public static xw4[] a(xw4[] xw4VarArr, xw4[] xw4VarArr2, long[] jArr) {
        int i;
        xw4[] xw4VarArr3 = (xw4[]) xw4VarArr2.clone();
        Arrays.sort(xw4VarArr3, new l23((byte) 22));
        long[] jArr2 = new long[xw4VarArr3.length];
        for (int i2 = 0; i2 < xw4VarArr3.length; i2++) {
            jArr2[i2] = xw4VarArr3[i2].b();
        }
        xw4[] xw4VarArr4 = new xw4[xw4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (xw4 xw4Var : xw4VarArr) {
            long b = xw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (xw4Var.c(xw4VarArr3[binarySearch])) {
                    xw4VarArr3[binarySearch] = xw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    xw4VarArr4[i3] = xw4Var;
                    i3++;
                }
                z = true;
            }
        }
        xw4[] xw4VarArr5 = new xw4[xw4VarArr3.length];
        int i4 = 0;
        for (xw4 xw4Var2 : xw4VarArr3) {
            if (Arrays.binarySearch(jArr, xw4Var2.b()) >= 0) {
                xw4VarArr5[i4] = xw4Var2;
                i4++;
            }
        }
        l23 l23Var = xw4.k;
        Arrays.sort(xw4VarArr5, 0, i4, l23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                xw4 xw4Var3 = xw4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(xw4VarArr, xw4Var3, l23Var);
                i = (binarySearch2 >= 0 && xw4VarArr[binarySearch2] == xw4Var3) ? i + 1 : 0;
            }
            return xw4VarArr;
        }
        return xx4.e(xw4VarArr4, i3, xw4VarArr5, 0, i4);
    }
}
