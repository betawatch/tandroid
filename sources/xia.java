// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xia {
    public static final wia Companion = new wia();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ xia(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            f7f.a(i, 15, via.a.d());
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
        if (!(obj instanceof xia)) {
            return false;
        }
        xia xiaVar = (xia) obj;
        return dy5.a(this.a, xiaVar.a) && dy5.a(this.b, xiaVar.b) && this.c == xiaVar.c && this.d == xiaVar.d;
    }

    public final int hashCode() {
        int h = (zu2.h(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return h + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public xia(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
