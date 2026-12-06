// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xga {
    public static final wga Companion = new wga();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ xga(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            p4f.a(i, 15, vga.a.d());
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
        if (!(obj instanceof xga)) {
            return false;
        }
        xga xgaVar = (xga) obj;
        return dw5.a(this.a, xgaVar.a) && dw5.a(this.b, xgaVar.b) && this.c == xgaVar.c && this.d == xgaVar.d;
    }

    public final int hashCode() {
        int i = (gu2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public xga(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
