// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class x2c {
    public final String c;
    public int d;
    public final /* synthetic */ y2c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public x2c(y2c y2cVar, String str) {
        this.e = y2cVar;
        this.c = str;
        y2cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : d37.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
