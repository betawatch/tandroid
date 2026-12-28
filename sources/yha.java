// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yha {
    public static final xha Companion = new xha();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ yha(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            xuh.a(i, 15, wha.a.d());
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
        if (!(obj instanceof yha)) {
            return false;
        }
        yha yhaVar = (yha) obj;
        return uy5.a(this.a, yhaVar.a) && uy5.a(this.b, yhaVar.b) && this.c == yhaVar.c && this.d == yhaVar.d;
    }

    public final int hashCode() {
        int k = (du2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public yha(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
