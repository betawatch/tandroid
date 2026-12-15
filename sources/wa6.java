// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class wa6 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public wa6(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static wa6 a(int i, int i2) {
        return new wa6(i, i2, -1, null, null);
    }

    public static wa6 b(int i, int i2, String str) {
        return new wa6(i, -1, i2, null, str);
    }
}
