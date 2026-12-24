// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vb0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final wb0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new wb0(str, this.e, this.c, this.a, this.d);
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
        w5c.h(ax2.o("Missing required properties:", sb));
        return null;
    }
}
