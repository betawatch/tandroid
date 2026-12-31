// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w90 extends oj2 {
    public final t90 a;

    public w90(t90 t90Var) {
        this.a = t90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oj2)) {
            return false;
        }
        oj2 oj2Var = (oj2) obj;
        Object obj2 = nj2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((w90) oj2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((nj2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + nj2.a + ", androidClientInfo=" + this.a + "}";
    }
}
