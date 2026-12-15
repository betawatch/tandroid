// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wia {
    public final cja a;
    public final rs b;

    public wia(cja cjaVar, rs rsVar) {
        this.a = cjaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wia)) {
            return false;
        }
        wia wiaVar = (wia) obj;
        return this.a.equals(wiaVar.a) && this.b.equals(wiaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (f84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + f84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
