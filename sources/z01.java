// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                return ps9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z01() {
    }
}
