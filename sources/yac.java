// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yac {
    public static final xac Companion = new xac();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ yac(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            pjf.a(i, 1, wac.a.d());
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
        return (obj instanceof yac) && this.a == ((yac) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public yac(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
