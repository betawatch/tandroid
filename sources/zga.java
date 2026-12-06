// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zga {
    public final fha a;
    public final ks b;

    public zga(fha fhaVar, ks ksVar) {
        this.a = fhaVar;
        this.b = ksVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zga)) {
            return false;
        }
        zga zgaVar = (zga) obj;
        return this.a.equals(zgaVar.a) && this.b.equals(zgaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (o74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + o74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
