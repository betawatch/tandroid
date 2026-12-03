// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class xj5 {
    public static int[] a() {
        return new int[]{10000, 3600, 400, 20, -10787210, -8681059, -14341066, 2000, 1800, ds7.C4, 10, -2013375, -1482439, -7666429, 500, 900, ds7.d3, 7, -1214690, -1214690, -6606592, ds7.Y3, 600, ds7.f2, 4, -1926647, -1926647, -6668800, 100, ds7.W4, ds7.u1, 3, -12539616, -12539616, -15244800, 50, ds7.E1, 80, 2, -12147733, -12147733, -16756594, 10, 60, 60, 1, -6988581, -6988581, -11991141, 0, 30, 30, 0, -6988581, -6988581, -11991141};
    }

    public static int b(int i, int i2, int i3) {
        int[] iArr = yg7.s1(i).U3;
        for (int i4 = 0; i4 < iArr.length / 7; i4++) {
            int i5 = i4 * 7;
            if (i2 >= iArr[i5]) {
                return iArr[i5 + 1 + i3];
            }
        }
        return 0;
    }
}
