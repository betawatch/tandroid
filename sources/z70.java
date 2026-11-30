// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z70 extends pj2 {
    public final w70 a;

    public z70(w70 w70Var) {
        this.a = w70Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pj2)) {
            return false;
        }
        pj2 pj2Var = (pj2) obj;
        Object obj2 = oj2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((z70) pj2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((oj2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + oj2.a + ", androidClientInfo=" + this.a + "}";
    }
}
