// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x80 extends wk2 {
    public final u80 a;

    public x80(u80 u80Var) {
        this.a = u80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wk2)) {
            return false;
        }
        wk2 wk2Var = (wk2) obj;
        Object obj2 = vk2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((x80) wk2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((vk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + vk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
