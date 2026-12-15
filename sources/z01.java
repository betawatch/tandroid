// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                return ms9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z01() {
    }
}
