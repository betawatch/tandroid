// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class xsd {
    public static sx4[] a(sx4[] sx4VarArr, sx4[] sx4VarArr2, long[] jArr) {
        int i;
        sx4[] sx4VarArr3 = (sx4[]) sx4VarArr2.clone();
        Arrays.sort(sx4VarArr3, new t23((byte) 22));
        long[] jArr2 = new long[sx4VarArr3.length];
        for (int i2 = 0; i2 < sx4VarArr3.length; i2++) {
            jArr2[i2] = sx4VarArr3[i2].b();
        }
        sx4[] sx4VarArr4 = new sx4[sx4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (sx4 sx4Var : sx4VarArr) {
            long b = sx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (sx4Var.c(sx4VarArr3[binarySearch])) {
                    sx4VarArr3[binarySearch] = sx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    sx4VarArr4[i3] = sx4Var;
                    i3++;
                }
                z = true;
            }
        }
        sx4[] sx4VarArr5 = new sx4[sx4VarArr3.length];
        int i4 = 0;
        for (sx4 sx4Var2 : sx4VarArr3) {
            if (Arrays.binarySearch(jArr, sx4Var2.b()) >= 0) {
                sx4VarArr5[i4] = sx4Var2;
                i4++;
            }
        }
        t23 t23Var = sx4.k;
        Arrays.sort(sx4VarArr5, 0, i4, t23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                sx4 sx4Var3 = sx4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(sx4VarArr, sx4Var3, t23Var);
                i = (binarySearch2 >= 0 && sx4VarArr[binarySearch2] == sx4Var3) ? i + 1 : 0;
            }
            return sx4VarArr;
        }
        return sy4.e(sx4VarArr4, i3, sx4VarArr5, 0, i4);
    }
}
