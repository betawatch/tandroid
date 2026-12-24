// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wka {
    public static final vka Companion = new vka();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ wka(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            qaf.a(i, 15, uka.a.d());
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
        if (!(obj instanceof wka)) {
            return false;
        }
        wka wkaVar = (wka) obj;
        return ry5.a(this.a, wkaVar.a) && ry5.a(this.b, wkaVar.b) && this.c == wkaVar.c && this.d == wkaVar.d;
    }

    public final int hashCode() {
        int h = (xu2.h(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return h + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public wka(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
