// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        xob.c(zt2.n("Missing required properties:", sb));
        return null;
    }
}
