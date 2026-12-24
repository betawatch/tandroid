// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wsa {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final yb3 e;
    public final String f;
    public final String g;

    public wsa(String str, String str2, int i, long j, yb3 yb3Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = yb3Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wsa)) {
            return false;
        }
        wsa wsaVar = (wsa) obj;
        return q46.a(this.a, wsaVar.a) && q46.a(this.b, wsaVar.b) && this.c == wsaVar.c && this.d == wsaVar.d && this.e.equals(wsaVar.e) && this.f.equals(wsaVar.f) && q46.a(this.g, wsaVar.g);
    }

    public final int hashCode() {
        int k = (ax2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return this.g.hashCode() + ax2.k((this.e.hashCode() + ((k + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
