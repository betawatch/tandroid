// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
