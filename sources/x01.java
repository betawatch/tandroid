// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public x01(long j, int i, int i2) {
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
                return loa.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x01() {
    }
}
