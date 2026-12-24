// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public w01(long j, int i, int i2) {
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
                return nu9.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ w01() {
    }
}
