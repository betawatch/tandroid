// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                return op9.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z01() {
    }
}
