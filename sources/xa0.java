// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xa0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final ya0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new ya0(str, this.e, this.c, this.a, this.d);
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
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }
}
