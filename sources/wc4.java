// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wc4 {
    public final Long a;
    public final int b;
    public final String c;

    public wc4(Long l, int i, String str) {
        this.a = l;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof wc4) && obj.toString().equals(toString());
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Long l = this.a;
        sb.append(l == null ? "-" : l.toString());
        sb.append("#");
        sb.append(this.b);
        sb.append(" ");
        String str = this.c;
        sb.append(str != null ? str : "-");
        return sb.toString();
    }
}
