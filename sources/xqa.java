// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xqa {
    public static final wqa Companion = new wqa();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ xqa(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            jif.a(i, 15, vqa.a.d());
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
        if (!(obj instanceof xqa)) {
            return false;
        }
        xqa xqaVar = (xqa) obj;
        return j36.a(this.a, xqaVar.a) && j36.a(this.b, xqaVar.b) && this.c == xqaVar.c && this.d == xqaVar.d;
    }

    public final int hashCode() {
        int k = (xv2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public xqa(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
