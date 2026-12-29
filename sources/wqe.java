// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class wqe {
    public final String c;
    public int d;
    public final /* synthetic */ xqe e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public wqe(xqe xqeVar, String str) {
        this.e = xqeVar;
        this.c = str;
        xqeVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : zt6.r(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
