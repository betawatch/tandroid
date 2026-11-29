// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class xi5 implements Comparable {
    public final String a;
    public final wi5 b;
    public final long c;
    public final int d;
    public final long e;
    public final ps3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public xi5(String str, wi5 wi5Var, long j, int i, long j2, ps3 ps3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = wi5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = ps3Var;
        this.h = str2;
        this.n = str3;
        this.r = j3;
        this.s = j4;
        this.w = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long longValue = l.longValue();
        long j = this.e;
        if (j > longValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
