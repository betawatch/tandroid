// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x22 {
    public int a = 1;
    public int b;
    public int c;
    public int d;
    public int e;

    public final boolean a() {
        int i = this.a;
        int i2 = 2;
        if ((i & 7) != 0) {
            int i3 = this.d;
            int i4 = this.b;
            if (((i3 > i4 ? 1 : i3 == i4 ? 2 : 4) & i) == 0) {
                return false;
            }
        }
        if ((i & sv7.w1) != 0) {
            int i5 = this.d;
            int i6 = this.c;
            if ((((i5 > i6 ? 1 : i5 == i6 ? 2 : 4) << 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 1792) != 0) {
            int i7 = this.e;
            int i8 = this.b;
            if ((((i7 > i8 ? 1 : i7 == i8 ? 2 : 4) << 8) & i) == 0) {
                return false;
            }
        }
        if ((i & 28672) != 0) {
            int i9 = this.e;
            int i10 = this.c;
            if (i9 > i10) {
                i2 = 1;
            } else if (i9 != i10) {
                i2 = 4;
            }
            if ((i & (i2 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }

    public final void b(int i, int i2, int i3, int i4) {
        int max = Math.max(1, i3);
        int max2 = Math.max(0, i4);
        int max3 = Math.max(i2, max2);
        int max4 = Math.max(0, i - (max3 << 1));
        int i5 = (max - 1) * max2;
        int max5 = Math.max(0, (max4 - i5) / max);
        int max6 = Math.max(0, (max4 - (max5 * max)) - i5);
        int i6 = max6 / 2;
        this.a = max;
        this.b = max2;
        this.c = max5;
        this.d = max3 + i6;
        this.e = ((max6 - i6) + max3) - max2;
    }
}
