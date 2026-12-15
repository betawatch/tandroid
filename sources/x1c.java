// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x1c {
    public static final w1c Companion = new w1c();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ x1c(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            h7f.a(i, 1, v1c.a.d());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x1c) && this.a == ((x1c) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public x1c(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
