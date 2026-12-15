// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yia {
    public static final xia Companion = new xia();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ yia(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            h7f.a(i, 15, wia.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yia)) {
            return false;
        }
        yia yiaVar = (yia) obj;
        return ey5.a(this.a, yiaVar.a) && ey5.a(this.b, yiaVar.b) && this.c == yiaVar.c && this.d == yiaVar.d;
    }

    public final int hashCode() {
        int h = (zu2.h(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return h + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public yia(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
