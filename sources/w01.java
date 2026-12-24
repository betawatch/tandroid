// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
