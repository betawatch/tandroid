// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class y0c {
    public final String c;
    public int d;
    public final /* synthetic */ z0c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public y0c(z0c z0cVar, String str) {
        this.e = z0cVar;
        this.c = str;
        z0cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : xz6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
