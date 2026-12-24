// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yka {
    public final ela a;
    public final rs b;

    public yka(ela elaVar, rs rsVar) {
        this.a = elaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yka)) {
            return false;
        }
        yka ykaVar = (yka) obj;
        return this.a.equals(ykaVar.a) && this.b.equals(ykaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (f84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + f84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
