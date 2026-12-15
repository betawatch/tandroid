// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public z01(long j, int i, int i2) {
        this.c = j;
        this.b = i;
        this.d = i2;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("part{");
                sb.append(this.c);
                sb.append(", ch=");
                sb.append(this.b);
                sb.append(", q=");
                return qs9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z01() {
    }
}
