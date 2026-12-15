// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z1c {
    public static final y1c Companion = new y1c();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ z1c(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            j7f.a(i, 1, x1c.a.d());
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
        return (obj instanceof z1c) && this.a == ((z1c) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public z1c(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
