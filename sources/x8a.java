// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x8a {
    public static final w8a Companion = new w8a();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ x8a(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            y6i.a(i, 15, v8a.a.d());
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
        if (!(obj instanceof x8a)) {
            return false;
        }
        x8a x8aVar = (x8a) obj;
        return mt5.a(this.a, x8aVar.a) && mt5.a(this.b, x8aVar.b) && this.c == x8aVar.c && this.d == x8aVar.d;
    }

    public final int hashCode() {
        int k = (sr2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public x8a(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
