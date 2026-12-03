// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class z90 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final aa0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new aa0(str, this.e, this.c, this.a, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.b == null) {
            sb.append(" symbol");
        }
        if ((this.f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f & 4) == 0) {
            sb.append(" importance");
        }
        knb.g(zt2.n("Missing required properties:", sb));
        return null;
    }
}
