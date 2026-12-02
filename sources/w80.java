// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w80 extends wk2 {
    public final t80 a;

    public w80(t80 t80Var) {
        this.a = t80Var;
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
            return this.a.equals(((w80) wk2Var).a);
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
