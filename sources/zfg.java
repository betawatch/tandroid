// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class zfg {
    public static py4[] a(py4[] py4VarArr, py4[] py4VarArr2, long[] jArr) {
        int i;
        py4[] py4VarArr3 = (py4[]) py4VarArr2.clone();
        Arrays.sort(py4VarArr3, new b23((byte) 23));
        long[] jArr2 = new long[py4VarArr3.length];
        for (int i2 = 0; i2 < py4VarArr3.length; i2++) {
            jArr2[i2] = py4VarArr3[i2].b();
        }
        py4[] py4VarArr4 = new py4[py4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (py4 py4Var : py4VarArr) {
            long b = py4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (py4Var.c(py4VarArr3[binarySearch])) {
                    py4VarArr3[binarySearch] = py4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    py4VarArr4[i3] = py4Var;
                    i3++;
                }
                z = true;
            }
        }
        py4[] py4VarArr5 = new py4[py4VarArr3.length];
        int i4 = 0;
        for (py4 py4Var2 : py4VarArr3) {
            if (Arrays.binarySearch(jArr, py4Var2.b()) >= 0) {
                py4VarArr5[i4] = py4Var2;
                i4++;
            }
        }
        b23 b23Var = py4.k;
        Arrays.sort(py4VarArr5, 0, i4, b23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                py4 py4Var3 = py4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(py4VarArr, py4Var3, b23Var);
                i = (binarySearch2 >= 0 && py4VarArr[binarySearch2] == py4Var3) ? i + 1 : 0;
            }
            return py4VarArr;
        }
        return oz4.e(py4VarArr4, i3, py4VarArr5, 0, i4);
    }
}
