// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class z2c {
    public final String c;
    public int d;
    public final /* synthetic */ a3c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public z2c(a3c a3cVar, String str) {
        this.e = a3cVar;
        this.c = str;
        a3cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : e37.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
