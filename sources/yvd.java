// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yvd {
    public static final int a(rs rsVar, Object obj, int i) {
        int i2 = rsVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = cr3.a(i2, i, rsVar.a);
            if (a < 0 || xt5.a(obj, rsVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && rsVar.a[i3] == i) {
                if (xt5.a(obj, rsVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && rsVar.a[i4] == i; i4--) {
                if (xt5.a(obj, rsVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            bg.b();
            return 0;
        }
    }
}
