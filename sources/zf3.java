// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zf3 extends fg3 implements Comparable {
    public final int e;
    public final int f;

    public zf3(int i, bcc bccVar, int i2, cg3 cg3Var, int i3) {
        super(i, bccVar, i2);
        int i4;
        this.e = e37.c(i3, cg3Var.B0) ? 1 : 0;
        is4 is4Var = this.d;
        int i5 = is4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = is4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // fg3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((zf3) obj).f);
    }
}
