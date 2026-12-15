// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zia {
    public final fja a;
    public final rs b;

    public zia(fja fjaVar, rs rsVar) {
        this.a = fjaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zia)) {
            return false;
        }
        zia ziaVar = (zia) obj;
        return this.a.equals(ziaVar.a) && this.b.equals(ziaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (h84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + h84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
