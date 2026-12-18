// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class va0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final wa0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new wa0(str, this.e, this.c, this.a, this.d);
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
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }
}
