// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class xlf {
    public static o25[] a(o25[] o25VarArr, o25[] o25VarArr2, long[] jArr) {
        int i;
        o25[] o25VarArr3 = (o25[]) o25VarArr2.clone();
        Arrays.sort(o25VarArr3, new v43((byte) 22));
        long[] jArr2 = new long[o25VarArr3.length];
        for (int i2 = 0; i2 < o25VarArr3.length; i2++) {
            jArr2[i2] = o25VarArr3[i2].b();
        }
        o25[] o25VarArr4 = new o25[o25VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (o25 o25Var : o25VarArr) {
            long b = o25Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (o25Var.c(o25VarArr3[binarySearch])) {
                    o25VarArr3[binarySearch] = o25Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    o25VarArr4[i3] = o25Var;
                    i3++;
                }
                z = true;
            }
        }
        o25[] o25VarArr5 = new o25[o25VarArr3.length];
        int i4 = 0;
        for (o25 o25Var2 : o25VarArr3) {
            if (Arrays.binarySearch(jArr, o25Var2.b()) >= 0) {
                o25VarArr5[i4] = o25Var2;
                i4++;
            }
        }
        v43 v43Var = o25.k;
        Arrays.sort(o25VarArr5, 0, i4, v43Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                o25 o25Var3 = o25VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(o25VarArr, o25Var3, v43Var);
                i = (binarySearch2 >= 0 && o25VarArr[binarySearch2] == o25Var3) ? i + 1 : 0;
            }
            return o25VarArr;
        }
        return o35.e(o25VarArr4, i3, o25VarArr5, 0, i4);
    }
}
