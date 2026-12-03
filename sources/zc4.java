// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zc4 {
    public long a;
    public int b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final wc4 j;
    public final String k;
    public int l;

    public zc4(long j, int i, long j2, int i2, int i3, int i4, int i5, wc4 wc4Var, String str) {
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = wc4Var;
        this.k = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(" ");
        sb.append(this.f);
        sb.append("/");
        sb.append(this.g);
        sb.append("ms ");
        sb.append(this.h);
        sb.append("/");
        sb.append(this.i);
        sb.append("‰ ");
        sb.append(this.k);
        sb.append(" ");
        Object obj = this.j;
        if (obj == null) {
            obj = "-#0 -";
        }
        sb.append(obj);
        return sb.toString();
    }
}
