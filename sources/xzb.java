// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xzb {
    public static final wzb Companion = new wzb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ xzb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            b5f.a(i, 1, vzb.a.d());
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
        return (obj instanceof xzb) && this.a == ((xzb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public xzb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
