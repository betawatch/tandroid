// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zqa {
    public final fra a;
    public final ss b;

    public zqa(fra fraVar, ss ssVar) {
        this.a = fraVar;
        this.b = ssVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqa)) {
            return false;
        }
        zqa zqaVar = (zqa) obj;
        return this.a.equals(zqaVar.a) && this.b.equals(zqaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (fb4.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + fb4.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
