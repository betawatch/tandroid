// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wk1 {
    public static final vk1 b = new vk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof wk1) {
            return this.a.equals(((wk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof uk1) {
            return ((uk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
