// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v90 extends si2 {
    public final s90 a;

    public v90(s90 s90Var) {
        this.a = s90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof si2)) {
            return false;
        }
        si2 si2Var = (si2) obj;
        Object obj2 = ri2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((v90) si2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((ri2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ri2.a + ", androidClientInfo=" + this.a + "}";
    }
}
