// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class vne {
    public final String c;
    public int d;
    public final /* synthetic */ wne e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public vne(wne wneVar, String str) {
        this.e = wneVar;
        this.c = str;
        wneVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : ss6.r(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
