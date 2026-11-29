// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z80 extends ok2 {
    public final w80 a;

    public z80(w80 w80Var) {
        this.a = w80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ok2)) {
            return false;
        }
        ok2 ok2Var = (ok2) obj;
        Object obj2 = nk2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((z80) ok2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((nk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + nk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
